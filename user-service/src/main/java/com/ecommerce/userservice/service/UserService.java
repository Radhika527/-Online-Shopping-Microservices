package com.ecommerce.userservice.service;
import com.ecommerce.userservice.entity.User; import com.ecommerce.userservice.repository.UserRepository;
import org.springframework.stereotype.Service; import java.util.*;
@Service public class UserService {
 private final UserRepository repo; public UserService(UserRepository repo){this.repo=repo;}
 public User create(User u){if(repo.existsByEmail(u.getEmail()))throw new IllegalArgumentException("Email already registered");return repo.save(u);}
 public List<User> all(){return repo.findAll();}
 public User one(Long id){return repo.findById(id).orElseThrow(()->new NoSuchElementException("User not found: "+id));}
 public User update(Long id,User in){User u=one(id);u.setName(in.getName());u.setEmail(in.getEmail());u.setPhone(in.getPhone());return repo.save(u);}
 public void delete(Long id){repo.delete(one(id));}
}
