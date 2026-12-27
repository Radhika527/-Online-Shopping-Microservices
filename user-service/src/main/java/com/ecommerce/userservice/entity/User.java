package com.ecommerce.userservice.entity;
import jakarta.persistence.*; import jakarta.validation.constraints.*;
@Entity @Table(name="users")
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String name;
 @Email @NotBlank @Column(unique=true) private String email;
 @NotBlank private String phone;
 public User(){} public Long getId(){return id;} public String getName(){return name;} public String getEmail(){return email;} public String getPhone(){return phone;}
 public void setName(String v){name=v;} public void setEmail(String v){email=v;} public void setPhone(String v){phone=v;}
}
