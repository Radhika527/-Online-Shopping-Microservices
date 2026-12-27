package com.ecommerce.paymentservice.controller;
import com.ecommerce.paymentservice.entity.Payment; import com.ecommerce.paymentservice.service.PaymentService;
import jakarta.validation.Valid; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/payments") public class PaymentController {
 private final PaymentService service; public PaymentController(PaymentService s){service=s;}
 @PostMapping public ResponseEntity<Payment> pay(@Valid @RequestBody Payment p){return ResponseEntity.status(201).body(service.pay(p));}
 @GetMapping("/{id}") public Payment one(@PathVariable Long id){return service.one(id);}
}
