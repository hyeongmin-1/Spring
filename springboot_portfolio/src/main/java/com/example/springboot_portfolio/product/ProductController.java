package com.example.springboot_portfolio.product;

import java.security.Principal;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

import com.example.springboot_portfolio.review.ReviewForm;
import com.example.springboot_portfolio.user.UseUser;
import com.example.springboot_portfolio.user.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RequestMapping("/product")
@Controller
public class ProductController {

    private final ProductService productService;
    private final UserService userService;
    
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/create")
    public String create(ProductForm productForm) {
        return "product_form";
    }
    
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create")
    public String create(
        @RequestParam String name,
        @RequestParam Integer price,
        @RequestParam String description,
        Principal principal) {
        
        UseUser user = this.userService.getUser(principal.getName());
        this.productService.create(name,price,description,user);
        return "redirect:/product/list";
    }
    
    @GetMapping("/list")
    public String list(Model model,@RequestParam(value = "page",defaultValue = "0") int page,
    @RequestParam(value = "kw",defaultValue = "") String kw) {
        Page<Product> paging = this.productService.getList(page,kw);
        model.addAttribute("paging",paging);
        model.addAttribute("kw", kw);
        return "product_list";
    }
    

    /*@GetMapping("/list")
    public String form(
        @RequestParam(value = "page" , defaultValue = "0") int page,
        @RequestParam(value = "keyword",required = false) String product,Model model) {
        
        Page<Product> paging = this.productService.getList(page, product);
        model.addAttribute("paging",paging);
        model.addAttribute("product",product);
        return "product_list";
    }*/
    
    @GetMapping(value = "/detail/{id}")
    public String detail(Model model,@PathVariable("id") Integer id,ReviewForm reviewForm) {
        Product product = this.productService.getProduct(id);
        model.addAttribute("product",product);
        return "product_detail";
    }

    @PreAuthorize("isAuthenticated()")
    @GetMapping("/delete/{id}")
    public String delete(Principal principal,@PathVariable("id") Integer id) {
        Product product = this.productService.getProduct(id);
        if(!product.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"삭제 권한이 없습니다.");
        }
        this.productService.delete(product);
        return "redirect:/";
    } 
    
    
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/update/{id}")
    public String upadate(Model model,@PathVariable("id") Integer id,Principal principal) {
        Product product = this.productService.getProduct(id);
        if(product.getAuthor() == null || !product.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST); 
        }
        model.addAttribute("product", product);
        return "product_delete";
    }

    @PostMapping("/update")
    public String update(
        @RequestParam("id") Integer Id,
        @RequestParam String name,
        @RequestParam Integer price,
        @RequestParam String description) {
        this.productService.upadate(Id, name, price, description);

        return "redirect:/product/list";
    }
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/modify/{id}")
    public String questionModify(ProductForm productForm,@PathVariable("id") Integer id,Principal principal) {
        Product product = this.productService.getProduct(id);
        if(!product.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"수정 권한이 없습니다.");
        }
        productForm.setName(product.getName());
        productForm.setDescription(product.getDescription());
        return "product_form";
    }
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/modify/{id}")
    public String questionModify(@Valid ProductForm productForm,BindingResult bindingResult,Principal principal, @PathVariable("id") Integer id) {
        if(bindingResult.hasErrors()){
            return "proudct_form";
        }
        Product product = this.productService.getProduct(id);
        if(!product.getAuthor().getUsername().equals(principal.getName())){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"수정 권한이 없습니다.");
        }
        this.productService.modify(product, productForm.getName(), productForm.getDescription());
        return String.format("redirect:/product/detail/%s",id);
    }
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/vote/{id}")
    public String productVote(Principal principal,@PathVariable("id") Integer id) {
        Product product = this.productService.getProduct(id);
        UseUser useUser = this.userService.getUser(principal.getName());
        this.productService.vote(product,useUser);
        return String.format("redirect:/product/detail/%s",id);
    }
    
    
}
