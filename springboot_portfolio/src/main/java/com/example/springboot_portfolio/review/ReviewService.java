package com.example.springboot_portfolio.review;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.springboot_portfolio.DataNotFoundException;
import com.example.springboot_portfolio.product.Product;
import com.example.springboot_portfolio.user.UseUser;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ReviewService {
    private final ReviewRepository reviewRepository;

    public Review create(Product product, String description,UseUser author){
        Review review = new Review();
        review.setDescription(description);
        review.setProduct(product);
        review.setAuthor(author);
        this.reviewRepository.save(review);
        return review;
    }
    public Review getReview(Integer id){
        Optional<Review> review = this.reviewRepository.findById(id);
        if(review.isPresent()){
            return review.get();
        }else{
            throw new DataNotFoundException("404 NOT FOUND");
        }
    }
    public void delete(Review review){        
        this.reviewRepository.delete(review);
    }
    public void upadate(Integer id ,String description){
        Review review = this.getReview(id);
        
        review.setDescription(description);
        review.setModifyDate(LocalDateTime.now());

        this.reviewRepository.save(review);
        
    }
    public void modify(Review review,String name,String description){
        review.setName(name);
        review.setDescription(description);
        review.setModifyDate(LocalDateTime.now());
        this.reviewRepository.save(review);
    }
    public void vote(Review review,UseUser useUser){
        review.getVoter().add(useUser);
        this.reviewRepository.save(review);
    }
}
