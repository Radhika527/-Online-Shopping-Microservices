package com.ecommerce.orderservice.service;
import com.ecommerce.orderservice.config.MessagingConfig;
import com.ecommerce.orderservice.entity.CustomerOrder;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import java.util.Map;
@Component
public class OrderEventPublisher {
 private final RabbitTemplate rabbit;
 public OrderEventPublisher(RabbitTemplate rabbit){this.rabbit=rabbit;}
 public void publishCreated(CustomerOrder order){
  rabbit.convertAndSend(MessagingConfig.EXCHANGE,MessagingConfig.ROUTING_KEY,
   Map.of("orderId",order.getId(),"userId",order.getUserId(),"productId",order.getProductId(),
          "quantity",order.getQuantity(),"totalAmount",order.getTotalAmount().toString()));
 }
}
