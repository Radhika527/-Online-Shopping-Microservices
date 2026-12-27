package com.ecommerce.productservice.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
@Entity @Table(name="products")
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String name;
 private String description;
 @NotNull @DecimalMin(value="0.01") @Digits(integer=10,fraction=2) private BigDecimal price;
 @Min(0) private int quantity;
 public Product() {}
 public Long getId(){return id;} public String getName(){return name;} public String getDescription(){return description;}
 public BigDecimal getPrice(){return price;} public int getQuantity(){return quantity;}
 public void setName(String v){name=v;} public void setDescription(String v){description=v;}
 public void setPrice(BigDecimal v){price=v;} public void setQuantity(int v){quantity=v;}
}
