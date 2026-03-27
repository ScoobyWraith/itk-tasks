package itk.academy.tasks.kafka;

import itk.academy.tasks.kafka.dto.CreatingTaskEvent;
import itk.academy.tasks.kafka.dto.SetAssignerEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${itk-tasks.kafka.topic.assign}")
    private String assignTopic;

    @Value("${itk-tasks.kafka.topic.task}")
    private String taskTopic;

    public void sendAssignEvent(SetAssignerEvent event) {
        kafkaTemplate.send(assignTopic, String.valueOf(event.getTaskId()), event);
    }

    public void sendCreateTaskEvent(CreatingTaskEvent event) {
        kafkaTemplate.send(taskTopic, String.valueOf(event.getTask().getId()), event);
    }
}
