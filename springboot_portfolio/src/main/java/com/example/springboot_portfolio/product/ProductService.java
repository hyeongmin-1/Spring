package com.example.springboot_portfolio.product;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.example.springboot_portfolio.DataNotFoundException;
import com.example.springboot_portfolio.review.Review;
import com.example.springboot_portfolio.user.UseUser;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service

public class ProductService {
    private final ProductRepository productRepository;

   /*public List<Product> getList(){
        return this.productRepository.findAll();
    }*/

    private Specification<Product> search(String kw){
        return new Specification<>() {
            private static final long serialVersionUID = 1L;
            @Override
            public Predicate toPredicate(Root<Product> q, CriteriaQuery<?> query, CriteriaBuilder cb){
                query.distinct(true);
                Join<Product,UseUser> u1 = q.join("author",JoinType.LEFT);
                Join<Product,Review> r = q.join("reviewList",JoinType.LEFT);
                Join<Review,UseUser> u2 = r.join("author",JoinType.LEFT);
                return cb.or(cb.like(q.get("name"), "%" + kw + "%"),
                       cb.like(q.get("description"), "%" + kw + "%"),
                       cb.like(u1.get("username"),"%" + kw + "%"),
                       cb.like(r.get("description"), "%" + kw + "%"),
                       cb.like(u2.get("username"),"%" + kw + "%"));
                
            }
        };
    }

    public Page<Product> getList(int page,String kw) {
    List<Sort.Order> sorts = new ArrayList<>();
    sorts.add(Sort.Order.desc("createDate"));
    Pageable pageable = PageRequest.of(page, 10,Sort.by(sorts));       
    return this.productRepository.findAllByKeyword(kw,pageable);
    }
    /*public Page<Product> getList(int page,String keyword){
        List<Sort.Order> sorts = new ArrayList<>();
        sorts.add(Sort.Order.desc("id"));
        Pageable pageable = PageRequest.of(page,10,Sort.by(sorts));
        if(keyword == null || keyword.isBlank()){
            return this.productRepository.findAll(pageable);
        }
        return this.productRepository.findByNameContaining(keyword,pageable);
    }*/

    public void create(String name, Integer price , String description,UseUser user){
        Product product = new Product();

        product.setName(name);
        product.setPrice(price);
        product.setDescription(description);
        product.setAuthor(user);
        product.setCreateDate(LocalDateTime.now());
        this.productRepository.save(product);
    }

    public Product getProduct(Integer id){
        Optional<Product> product = this.productRepository.findById(id);
        if(product.isPresent()){
            return product.get();
        }else{
            throw new DataNotFoundException("404 NOT FOUND");
        }
        
    }
    /*public List<Product> getfindName(String keyword){
        if(keyword == null || keyword.isBlank()){
            return this.productRepository.findAll();
        }
        return this.productRepository.findByNameContaining(keyword);
    }*/

    public void delete(Product product){        
        this.productRepository.delete(product);
    }

    public void upadate(Integer id , String name, Integer price,String description){
        Product product = this.getProduct(id);

        product.setName(name);
        product.setPrice(price);
        product.setDescription(description);
        product.setModifyDate(LocalDateTime.now());

        this.productRepository.save(product);
        
    }
    public void modify(Product product,String name,String description){
        product.setName(name);
        product.setDescription(description);
        product.setModifyDate(LocalDateTime.now());
        this.productRepository.save(product);
    }
    public void vote(Product product, UseUser useUser){
        product.getVoter().add(useUser);
        this.productRepository.save(product);
    }

}
