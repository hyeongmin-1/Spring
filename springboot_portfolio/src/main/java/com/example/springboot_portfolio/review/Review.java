package com.example.springboot_portfolio.review;


import java.time.LocalDateTime;
import java.util.Set;

import com.example.springboot_portfolio.product.Product;
import com.example.springboot_portfolio.user.UseUser;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 300)
    private String name;

    @Column
    private Integer price;

    @Column(length = 300)
    private String description;
    
    @ManyToOne
    private Product product;
    
    @ManyToOne
    private UseUser author;
    
    private LocalDateTime createDate;

    private LocalDateTime modifyDate;

    @ManyToMany
    Set<UseUser> voter;

}
