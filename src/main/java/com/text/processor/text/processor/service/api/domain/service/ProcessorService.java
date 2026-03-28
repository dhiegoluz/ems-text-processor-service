package com.text.processor.text.processor.service.api.domain.service;

import com.text.processor.text.processor.service.api.domain.model.PostInput;
import com.text.processor.text.processor.service.api.domain.model.PostOutput;
import com.text.processor.text.processor.service.infrastructure.rabbitmq.RabbitMQConfig;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProcessorService {

    private final RabbitTemplate rabbitTemplate;

    public void processTextFromQueue(PostInput postInput) {

        int bodyWords = postInput.getBody().trim().split("\\s+").length;

        double calculatedValue = bodyWords * 0.1;

        PostOutput postOutput = PostOutput.builder().postId(postInput.getPostId())
                .wordCount(bodyWords)
                .calculatedValue(calculatedValue).build();

        rabbitTemplate.convertAndSend(RabbitMQConfig.FANOUT_EXCHANGE, "", postOutput);
    }
}
