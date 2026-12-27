package com.ecommerce.productservice.controller;
import com.ecommerce.productservice.entity.Product;
import com.ecommerce.productservice.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController @RequestMapping("/api/products")
public class ProductController {
 private final ProductService service;
 public ProductController(ProductService service){this.service=service;}
 @PostMapping public ResponseEntity<Product> create(@Valid @RequestBody Product p){return ResponseEntity.status(201).body(service.create(p));}
 @GetMapping public List<Product> all(){return service.all();}
 @GetMapping("/{id}") public Product one(@PathVariable Long id){return service.one(id);}
 @PutMapping("/{id}") public Product update(@PathVariable Long id,@Valid @RequestBody Product p){return service.update(id,p);}
 @PatchMapping("/{id}/stock") public Product stock(@PathVariable Long id,@RequestParam int delta){return service.changeStock(id,delta);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
}
