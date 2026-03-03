package org.example;

import org.springframework.amqp.rabbit.config.DirectRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.connection.PooledChannelConnectionFactory;
import org.springframework.amqp.rabbit.listener.DirectMessageListenerContainer;
import org.springframework.amqp.rabbit.listener.RabbitListenerContainerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
class GoodConfiguration {

    @Bean
    public RabbitListenerContainerFactory<DirectMessageListenerContainer> goodRabbitListenerContainerFactory() {
        var listenerContainerFactory = new DirectRabbitListenerContainerFactory();
        listenerContainerFactory.setConsumersPerQueue(1);
        listenerContainerFactory.setConnectionFactory(buildConnectionFactory());
        return listenerContainerFactory;
    }

    private ConnectionFactory buildConnectionFactory() {
        var connectionFactory = new PooledChannelConnectionFactory(buildRabbitConnectionFactory());
        connectionFactory.setHost("localhost");
        connectionFactory.setPort(5672);
        connectionFactory.setUsername("admin");
        connectionFactory.setPassword("admin");
        connectionFactory.setRequestedHeartBeat(5);
        connectionFactory.setVirtualHost("test.vhost");
        return connectionFactory;
    }

    private com.rabbitmq.client.ConnectionFactory buildRabbitConnectionFactory() {
        com.rabbitmq.client.ConnectionFactory connectionFactory =
                new com.rabbitmq.client.ConnectionFactory();
        connectionFactory.setAutomaticRecoveryEnabled(false);
        return connectionFactory;
    }

}
