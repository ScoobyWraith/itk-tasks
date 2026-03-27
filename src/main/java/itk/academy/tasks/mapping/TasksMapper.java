package itk.academy.tasks.mapping;

import itk.academy.tasks.dto.AssignerDto;
import itk.academy.tasks.dto.CreateTaskDto;
import itk.academy.tasks.dto.TaskDto;
import itk.academy.tasks.entity.Task;
import itk.academy.tasks.entity.User;

public class TasksMapper {
    public static Task fromCreateTaskDto(CreateTaskDto createTaskDto, User assigner) {
        return Task.builder()
                .assigner(assigner)
                .name(createTaskDto.getName())
                .description(createTaskDto.getDescription())
                .build();
    }

    public static TaskDto toTaskDto(Task task, AssignerDto assignerDto) {
        return TaskDto.builder()
                .id(task.getId())
                .assigner(assignerDto)
                .name(task.getName())
                .description(task.getDescription())
                .status(task.getStatus().toString())
                .build();
    }
}
