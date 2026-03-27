package itk.academy.tasks.service;

import itk.academy.tasks.controller.ViewParams;
import itk.academy.tasks.dto.CreateTaskDto;
import itk.academy.tasks.dto.TaskDto;
import itk.academy.tasks.entity.Task;
import org.springframework.data.domain.Page;

import java.util.Set;

public interface TasksService {
    TaskDto createTask(CreateTaskDto createTaskDto);

    TaskDto getTask(int taskId);

    Page<TaskDto> getTasks(Set<Task.Status> statuses, Set<Integer> assignerIds, ViewParams viewParams);

    TaskDto assign(int taskId, int assignerId);

    TaskDto changeStatus(int taskId, Task.Status status);
}
