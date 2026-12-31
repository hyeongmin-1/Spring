package com.example.springboot_portfolio.product;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import com.example.springboot_portfolio.review.Review;
import com.example.springboot_portfolio.user.UseUser;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 300)
    private String name;

    @Column
    private Integer price;

    @Column(length = 300)
    private String description;

    
    @OneToMany(mappedBy = "product",cascade = CascadeType.REMOVE)
    private List<Review> reviewList;

    @ManyToOne
    private UseUser author;

    private LocalDateTime createDate;

    private LocalDateTime modifyDate;

    @ManyToMany
    Set<UseUser> voter;
}
