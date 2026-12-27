package com.ecommerce.paymentservice.config;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import java.util.Map;
@Component
public class OrderEventListener {
 @RabbitListener(queues="order.created.payment.audit")
 public void onOrderCreated(Map<String,Object> event){
  // Demonstration consumer: records the event in application logs.
  // Payment itself is invoked synchronously by Order Service in this starter.
  System.out.println("Received order-created event: "+event);
 }
}
