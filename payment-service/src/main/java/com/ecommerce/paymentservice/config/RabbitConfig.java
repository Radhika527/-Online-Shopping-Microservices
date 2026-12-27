package com.ecommerce.paymentservice.config;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class RabbitConfig {
 @Bean public Queue orderCreatedQueue(){return QueueBuilder.durable("order.created.payment.audit").build();}
}
