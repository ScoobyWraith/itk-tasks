package itk.academy.tasks.controller;

import itk.academy.tasks.dto.CreateTaskDto;
import itk.academy.tasks.dto.TaskDto;
import itk.academy.tasks.entity.Task;
import itk.academy.tasks.enums.Sorting;
import itk.academy.tasks.exception.BadRequest;
import itk.academy.tasks.service.TasksService;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("${itk-tasks.api.resources.tasks}")
public class TasksController {
    private final TasksService tasksService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskDto createTask(@Valid @RequestBody CreateTaskDto createTaskDto) {
        log.info("Request to create task: {}", createTaskDto);

        return tasksService.createTask(createTaskDto);
    }

    @GetMapping("/{taskId}")
    @ResponseStatus(HttpStatus.OK)
    public TaskDto getTask(@PathVariable int taskId) {
        log.info("Request to get task: {}", taskId);

        return tasksService.getTask(taskId);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<TaskDto> getTasks(@RequestParam(required = false) Set<String> statuses,
                                  @RequestParam(required = false) Set<Integer> assignerIds,
                                  @RequestParam(required = false, defaultValue = "0") int page,
                                  @RequestParam(required = false, defaultValue = "10") int limit,
                                  @RequestParam(required = false, defaultValue = "ASC") String sort) {
        log.info("Request to get tasks");

        Set<Task.Status> correctStatuses = statuses == null
                ? null
                : statuses
                    .stream()
                    .map(st -> processAndCheckEnumType(Task.Status.class, st))
                    .collect(Collectors.toSet());

        ViewParams viewParams = ViewParams.builder()
                .limit(limit)
                .page(page)
                .sort(processAndCheckEnumType(Sorting.class, sort))
                .build();

        return tasksService.getTasks(correctStatuses, assignerIds, viewParams);
    }

    @PatchMapping("/{taskId}/assign")
    @ResponseStatus(HttpStatus.OK)
    public TaskDto assign(@PathVariable int taskId, @RequestParam int assignerId) {
        log.info("Request to assign task {} to user {}", taskId, assignerId);

        return tasksService.assign(taskId, assignerId);
    }

    @PatchMapping("/{taskId}/changeStatus")
    @ResponseStatus(HttpStatus.OK)
    public TaskDto changeStatus(@PathVariable int taskId, @RequestParam String status) {
        log.info("Request to change status for task {} to {}", taskId, status);

        return tasksService.changeStatus(taskId, processAndCheckEnumType(Task.Status.class, status));
    }

    private static <T extends Enum<T>> T processAndCheckEnumType(Class<T> anyEnum, String rawValue) {
        try {
            return Enum.valueOf(anyEnum, rawValue.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            String supportedValues = Arrays
                    .stream(anyEnum.getEnumConstants())
                    .map(Object::toString)
                    .collect(Collectors.joining(", "));

            throw new BadRequest("Wrong enum value '%s'. Supported values: %s", rawValue, supportedValues);
        }
    }
}
