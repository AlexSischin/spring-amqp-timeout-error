package org.example;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class PrintListener {

    @RabbitListener(queues = "test.queue", containerFactory = "badRabbitListenerContainerFactory")
    // @RabbitListener(queues = "test.queue", containerFactory = "goodRabbitListenerContainerFactory")
    public void onMessage(String payload) {
        System.out.println("Received: " + payload);
    }

}