package com.ecommerce.orderservice.client;
import org.springframework.cloud.openfeign.FeignClient; import org.springframework.web.bind.annotation.*;
@FeignClient(name="user-service")
public interface UserClient {
 @GetMapping("/api/users/{id}") UserDto get(@PathVariable("id") Long id);
 record UserDto(Long id,String name,String email,String phone){}
}
