package itk.academy.tasks.kafka.dto;

import itk.academy.tasks.entity.Task;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@ToString
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreatingTaskEvent {
    Task task;
    final Instant ts = Instant.now();

    public CreatingTaskEvent(Task task) {
        this.task = task;
    }
}
