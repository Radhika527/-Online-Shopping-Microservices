package com.ecommerce.paymentservice.service;
import com.ecommerce.paymentservice.entity.Payment; import com.ecommerce.paymentservice.repository.PaymentRepository;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class PaymentService {
 private final PaymentRepository repo; public PaymentService(PaymentRepository r){repo=r;}
 public Payment pay(Payment p){return repo.save(p);}
 public Payment one(Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("Payment not found: "+id));}
}
