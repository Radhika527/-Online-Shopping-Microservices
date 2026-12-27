package com.ecommerce.orderservice.config;
import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class MessagingConfig {
 public static final String EXCHANGE = "shopping.events";
 public static final String QUEUE = "order.created.payment.audit";
 public static final String ROUTING_KEY = "order.created";
 @Bean public TopicExchange shoppingExchange(){return new TopicExchange(EXCHANGE);}
 @Bean public Queue orderCreatedQueue(){return QueueBuilder.durable(QUEUE).build();}
 @Bean public Binding orderCreatedBinding(Queue orderCreatedQueue,TopicExchange shoppingExchange){
  return BindingBuilder.bind(orderCreatedQueue).to(shoppingExchange).with(ROUTING_KEY);
 }
}
