package com.ecommerce.orderservice.service;
import com.ecommerce.orderservice.entity.*; import com.ecommerce.orderservice.repository.OrderRepository;
import com.ecommerce.orderservice.client.*; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker; import java.util.*;
@Service public class OrderService {
 private final OrderRepository repo; private final ProductClient products; private final UserClient users; private final PaymentClient payments; private final OrderEventPublisher events;
 public OrderService(OrderRepository r,ProductClient p,UserClient u,PaymentClient pay,OrderEventPublisher events){repo=r;products=p;users=u;payments=pay;this.events=events;}
 @Transactional @CircuitBreaker(name="remoteServices") public CustomerOrder create(CustomerOrder input){
  users.get(input.getUserId()); var product=products.get(input.getProductId());
  if(input.getQuantity()<1)throw new IllegalArgumentException("Quantity must be at least 1");
  BigDecimal total=product.price().multiply(BigDecimal.valueOf(input.getQuantity()));
  products.stock(input.getProductId(),-input.getQuantity());
  input.setTotalAmount(total); input.setStatus(OrderStatus.CREATED);
  CustomerOrder saved=repo.save(input);  events.publishCreated(saved);
  try { var payment=payments.pay(new PaymentClient.PaymentRequest(saved.getId(),saved.getUserId(),total));
   saved.setStatus("SUCCESS".equals(payment.status())?OrderStatus.PAID:OrderStatus.PAYMENT_FAILED);
  } catch(Exception ex){saved.setStatus(OrderStatus.PAYMENT_FAILED);}
  return repo.save(saved);
 }
 public List<CustomerOrder> all(){return repo.findAll();}
 public CustomerOrder one(Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Order not found: "+id));}
 public CustomerOrder status(Long id,OrderStatus status){CustomerOrder o=one(id);o.setStatus(status);return repo.save(o);}
}
