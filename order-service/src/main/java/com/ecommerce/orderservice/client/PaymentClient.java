package com.ecommerce.orderservice.client;
import org.springframework.cloud.openfeign.FeignClient; import org.springframework.web.bind.annotation.*; import java.math.BigDecimal;
@FeignClient(name="payment-service")
public interface PaymentClient {
 @PostMapping("/api/payments") PaymentDto pay(@RequestBody PaymentRequest request);
 record PaymentRequest(Long orderId,Long userId,BigDecimal amount){}
 record PaymentDto(Long id,Long orderId,Long userId,BigDecimal amount,String status){}
}
