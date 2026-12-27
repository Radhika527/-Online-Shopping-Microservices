package com.ecommerce.orderservice.entity;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.math.BigDecimal; import java.time.Instant;
@Entity @Table(name="orders")
public class CustomerOrder {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotNull private Long userId; @NotNull private Long productId; @Min(1) private int quantity;
 @NotNull private BigDecimal totalAmount; @Enumerated(EnumType.STRING) private OrderStatus status=OrderStatus.CREATED;
 private Instant createdAt=Instant.now();
 public CustomerOrder(){} public Long getId(){return id;} public Long getUserId(){return userId;} public Long getProductId(){return productId;}
 public int getQuantity(){return quantity;} public BigDecimal getTotalAmount(){return totalAmount;} public OrderStatus getStatus(){return status;}
 public Instant getCreatedAt(){return createdAt;} public void setUserId(Long v){userId=v;} public void setProductId(Long v){productId=v;}
 public void setQuantity(int v){quantity=v;} public void setTotalAmount(BigDecimal v){totalAmount=v;} public void setStatus(OrderStatus v){status=v;}
}
