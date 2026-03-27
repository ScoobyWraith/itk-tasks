package itk.academy.tasks.kafka;

import itk.academy.tasks.kafka.dto.CreatingTaskEvent;
import itk.academy.tasks.kafka.dto.SetAssignerEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TestKafkaConsumer {
    @KafkaListener(topics = "${itk-tasks.kafka.topic.assign}")
    public void consumeAssign(SetAssignerEvent event) {
        log.info("Event from 'assign' topic: {}", event);
    }

    @KafkaListener(topics = "${itk-tasks.kafka.topic.task}")
    public void consumeCreate(CreatingTaskEvent event) {
        log.info("Event from 'task' topic: {}", event);
    }
}
