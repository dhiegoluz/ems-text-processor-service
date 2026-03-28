package com.text.processor.text.processor.service.infrastructure.rabbitmq;

import com.text.processor.text.processor.service.api.domain.model.PostInput;
import com.text.processor.text.processor.service.api.domain.service.ProcessorService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class RabbitMQListener {

    private final ProcessorService processorService;

    @RabbitListener(queues = RabbitMQConfig.QUEUE_PROCESS_CONSUMING_TEMPERATURE, concurrency = "2-3")
    public void handle(@Payload PostInput postInput) {

        processorService.processTextFromQueue(postInput);
    }
}