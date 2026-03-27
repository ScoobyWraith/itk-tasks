package itk.academy.tasks.service.impl;

import itk.academy.tasks.controller.ViewParams;
import itk.academy.tasks.dto.CreateTaskDto;
import itk.academy.tasks.dto.TaskDto;
import itk.academy.tasks.entity.Task;
import itk.academy.tasks.entity.User;
import itk.academy.tasks.enums.Sorting;
import itk.academy.tasks.exception.NotFound;
import itk.academy.tasks.kafka.KafkaProducerService;
import itk.academy.tasks.kafka.dto.CreatingTaskEvent;
import itk.academy.tasks.kafka.dto.SetAssignerEvent;
import itk.academy.tasks.mapping.TasksMapper;
import itk.academy.tasks.mapping.UserMapper;
import itk.academy.tasks.service.TasksService;
import itk.academy.tasks.storage.TaskRepository;
import itk.academy.tasks.storage.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TasksService {
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;

    private final KafkaProducerService producerService;

    @Override
    public TaskDto createTask(CreateTaskDto createTaskDto) {
        User assigner = null;

        if (createTaskDto.getAssignerId() != null) {
            assigner = getUserWithCheck(createTaskDto.getAssignerId());
        }

        Task task = TasksMapper.fromCreateTaskDto(createTaskDto, assigner);
        task = taskRepository.save(task);

        producerService.sendCreateTaskEvent(new CreatingTaskEvent(task));

        return TasksMapper.toTaskDto(task, UserMapper.toAssignerDto(task.getAssigner()));
    }

    @Override
    public TaskDto getTask(int taskId) {
        Task task = getTaskWithCheck(taskId);
        return TasksMapper.toTaskDto(task, UserMapper.toAssignerDto(task.getAssigner()));
    }

    @Override
    public Page<TaskDto> getTasks(Set<Task.Status> statuses, Set<Integer> assignerIds, ViewParams viewParams) {
        Sort sorting = Sort.by("id");
        sorting = viewParams.getSort() == Sorting.ASC ? sorting.ascending() : sorting.descending();

        statuses = statuses == null || statuses.isEmpty() ? null : statuses;
        assignerIds = assignerIds == null || assignerIds.isEmpty() ? null : assignerIds;

        Pageable pageable = PageRequest.of(viewParams.getPage(), viewParams.getLimit(), sorting);
        Page<Task> tasks = taskRepository.filterTasks(assignerIds, statuses, pageable);

        return tasks
                .map(t -> TasksMapper.toTaskDto(t, UserMapper.toAssignerDto(t.getAssigner())));
    }

    @Override
    public TaskDto assign(int taskId, int assignerId) {
        Task task = getTaskWithCheck(taskId);
        User user = getUserWithCheck(assignerId);
        task.setAssigner(user);
        task = taskRepository.save(task);

        producerService.sendAssignEvent(new SetAssignerEvent(taskId, assignerId));

        return TasksMapper.toTaskDto(task, UserMapper.toAssignerDto(task.getAssigner()));
    }

    @Override
    public TaskDto changeStatus(int taskId, Task.Status status) {
        Task task = getTaskWithCheck(taskId);
        task.setStatus(status);
        task = taskRepository.save(task);
        return TasksMapper.toTaskDto(task, UserMapper.toAssignerDto(task.getAssigner()));
    }

    private Task getTaskWithCheck(int taskId) {
        return taskRepository
                .findById(taskId)
                .orElseThrow(() -> new NotFound("Task with id %d not found", taskId));
    }

    private User getUserWithCheck(int userId) {
        return userRepository
                .findById(userId)
                .orElseThrow(() -> new NotFound("User with id %d not found", userId));
    }
}
