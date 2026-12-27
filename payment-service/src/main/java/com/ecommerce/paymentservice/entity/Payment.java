package com.ecommerce.paymentservice.entity;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.math.BigDecimal; import java.time.Instant;
@Entity @Table(name="payments") public class Payment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotNull private Long orderId; @NotNull private Long userId; @NotNull @DecimalMin("0.01") private BigDecimal amount;
 private String status="SUCCESS"; private Instant createdAt=Instant.now();
 public Payment(){} public Long getId(){return id;} public Long getOrderId(){return orderId;} public Long getUserId(){return userId;}
 public BigDecimal getAmount(){return amount;} public String getStatus(){return status;} public Instant getCreatedAt(){return createdAt;}
 public void setOrderId(Long v){orderId=v;} public void setUserId(Long v){userId=v;} public void setAmount(BigDecimal v){amount=v;}
}
