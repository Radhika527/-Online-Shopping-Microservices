package com.ecommerce.orderservice.controller;
import com.ecommerce.orderservice.entity.*; import com.ecommerce.orderservice.service.OrderService;
import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*; import org.springframework.http.ResponseEntity; import java.util.*;
@RestController @RequestMapping("/api/orders") public class OrderController {
 private final OrderService service; public OrderController(OrderService s){service=s;}
 @PostMapping public ResponseEntity<CustomerOrder> create(@Valid @RequestBody CustomerOrder o){return ResponseEntity.status(201).body(service.create(o));}
 @GetMapping public List<CustomerOrder> all(){return service.all();}
 @GetMapping("/{id}") public CustomerOrder one(@PathVariable Long id){return service.one(id);}
 @PutMapping("/{id}/status") public CustomerOrder status(@PathVariable Long id,@RequestParam OrderStatus value){return service.status(id,value);}
}
