package com.example.springboot_portfolio.review;

import java.security.Principal;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.springboot_portfolio.product.Product;
import com.example.springboot_portfolio.product.ProductForm;
import com.example.springboot_portfolio.product.ProductService;
import com.example.springboot_portfolio.user.UseUser;
import com.example.springboot_portfolio.user.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;



@RequestMapping("/review")
@RequiredArgsConstructor
@Controller
public class ReviewController {
    private final ReviewService reviewService;
    private final ProductService productService;
    private final UserService userService;

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create/{id}")
    public String createReview(Model model,@PathVariable("id") Integer id,
        @Valid ReviewForm reviewForm, BindingResult bindingResult,Principal principal){
            Product product = this.productService.getProduct(id);
            UseUser useUser = this.userService.getUser(principal.getName());
            if(bindingResult.hasErrors()){
                model.addAttribute("product",product);
                return "product_detail";
            }
            Review review = this.reviewService.create(product, reviewForm.getDescription(), useUser);
            return String.format("redirect:/product/detail/%s#review_%s",review.getProduct().getId(),review.getId());
        }
    
    @GetMapping("/update")
    public String answerUpdate(ReviewForm reviewForm,@PathVariable("id") Integer id) {
        Review review = this.reviewService.getReview(id);
        reviewForm.setDescription(review.getDescription());
        return "review_form";
    }
    
    @PostMapping("/update")
    public String update(
        @RequestParam Integer id,
        @RequestParam String description) {        
        
        this.reviewService.upadate(id, description);
        
        return "redirect:/product/list";
    }
    @GetMapping(value = "/detail/{id}")
    public String detail(Model model,@PathVariable("id") Integer id,ProductForm productForm) {
        Review review = this.reviewService.getReview(id);
        model.addAttribute("review",review);
        return "product_detail";
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/delete/{id}")
    public String delete(Principal principal,@PathVariable("id") Integer id) {
        Review review = this.reviewService.getReview(id);
        if(!review.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"삭제 권한이 없습니다.");
        }
        this.reviewService.delete(review);
        return "redirect:/";
    } 
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/vote/{id}")
    public String reviewVote(Principal principal,@PathVariable("id") Integer id) {
        Review review = this.reviewService.getReview(id);
        UseUser useUser = this.userService.getUser(principal.getName());
        this.reviewService.vote(review, useUser);
        return String.format("redirect:/product/detail/%s#review_%s",review.getProduct().getId(),review.getId());
    }
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify/{id}")
    public String questionModify(ReviewForm reviewForm,@PathVariable("id") Integer id,Principal principal) {
        Review review = this.reviewService.getReview(id);
        if(!review.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"수정 권한이 없습니다.");
        }        
        reviewForm.setDescription(reviewForm.getDescription());
        return "review_form";
    }
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/modify/{id}")
    public String questionModify(@Valid ReviewForm reviewForm,BindingResult bindingResult,Principal principal, @PathVariable("id") Integer id) {
        if(bindingResult.hasErrors()){
            return "review_form";
        }
        Review review = this.reviewService.getReview(id);
        if(!review.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"수정 권한이 없습니다.");
        }
        this.reviewService.modify(review, review.getName(), reviewForm.getDescription());
        return String.format("redirect:/product/detail/%s#review_%s",review.getProduct().getId(),review.getId());
    }
    
}
    

