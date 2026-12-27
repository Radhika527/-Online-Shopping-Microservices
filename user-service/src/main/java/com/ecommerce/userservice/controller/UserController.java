package com.ecommerce.userservice.controller;
import com.ecommerce.userservice.entity.User; import com.ecommerce.userservice.service.UserService;
import jakarta.validation.Valid; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*; import java.util.*;
@RestController @RequestMapping("/api/users") public class UserController {
 private final UserService service; public UserController(UserService service){this.service=service;}
 @PostMapping public ResponseEntity<User> create(@Valid @RequestBody User u){return ResponseEntity.status(201).body(service.create(u));}
 @GetMapping public List<User> all(){return service.all();}
 @GetMapping("/{id}") public User one(@PathVariable Long id){return service.one(id);}
 @PutMapping("/{id}") public User update(@PathVariable Long id,@Valid @RequestBody User u){return service.update(id,u);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
}
