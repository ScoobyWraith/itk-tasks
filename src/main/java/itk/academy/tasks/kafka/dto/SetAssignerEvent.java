package itk.academy.tasks.kafka.dto;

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
public class SetAssignerEvent {
    int taskId;
    int assignerId;
    final Instant ts = Instant.now();

    public SetAssignerEvent(int taskId, int assignerId) {
        this.assignerId = assignerId;
        this.taskId = taskId;
    }
}
