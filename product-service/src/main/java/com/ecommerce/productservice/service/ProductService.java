package com.ecommerce.productservice.service;
import com.ecommerce.productservice.entity.Product;
import com.ecommerce.productservice.repository.ProductRepository;
import com.ecommerce.productservice.exception.ProductNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
public class ProductService {
 private final ProductRepository repo;
 public ProductService(ProductRepository repo){this.repo=repo;}
 public Product create(Product p){return repo.save(p);}
 public List<Product> all(){return repo.findAll();}
 public Product one(Long id){return repo.findById(id).orElseThrow(()->new ProductNotFoundException(id));}
 @Transactional public Product update(Long id,Product input){Product p=one(id);p.setName(input.getName());p.setDescription(input.getDescription());p.setPrice(input.getPrice());p.setQuantity(input.getQuantity());return p;}
 @Transactional public Product changeStock(Long id,int delta){Product p=one(id);int next=p.getQuantity()+delta;if(next<0)throw new IllegalArgumentException("Insufficient stock");p.setQuantity(next);return p;}
 public void delete(Long id){repo.delete(one(id));}
}
