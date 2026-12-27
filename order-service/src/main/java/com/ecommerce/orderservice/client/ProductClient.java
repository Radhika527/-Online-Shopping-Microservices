package com.ecommerce.orderservice.client;
import org.springframework.cloud.openfeign.FeignClient; import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
@FeignClient(name="product-service")
public interface ProductClient {
 @GetMapping("/api/products/{id}") ProductDto get(@PathVariable("id") Long id);
 @PatchMapping("/api/products/{id}/stock") ProductDto stock(@PathVariable("id") Long id,@RequestParam("delta") int delta);
 record ProductDto(Long id,String name,String description,BigDecimal price,int quantity){}
}
