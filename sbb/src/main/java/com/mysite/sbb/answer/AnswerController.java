package com.mysite.sbb.answer;

import java.security.Principal;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.mysite.sbb.question.Question;
import com.mysite.sbb.question.QuestionService;
import com.mysite.sbb.user.SiteUser;
import com.mysite.sbb.user.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;




@RequestMapping("/answer")
@RequiredArgsConstructor
@Controller
public class AnswerController {
    private final AnswerService answerService;
    private final QuestionService questionService;
    private final UserService userService;
   
    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create/{id}")
    public String createAnswer(Model model, @PathVariable("id") Integer id,
        @Valid AnswerForm answerForm, BindingResult bindingResult,Principal principal){
            Question question = this.questionService.getQuestion(id);
            SiteUser siteUser = this.userService.getUser(principal.getName());
            if(bindingResult.hasErrors()){
                model.addAttribute("question",question);
                return "question_detail";
            }
            Answer answer = this.answerService.create(question,answerForm.getContent(),siteUser);
            return String.format("redirect:/question/detail/%s#answer_%s",answer.getQuestion().getId(),answer.getId());
        }
    @GetMapping("/update")
    public String answerUpdate(AnswerForm answerForm,@PathVariable("id") Integer id) {
        Answer answer = this.answerService.getAnswer(id);
        answerForm.setContent(answer.getContent());
        return "answer_form";
    }
    
    @PostMapping("/update")
    public String update(
        @RequestParam Integer id,
        @RequestParam String content ) {        
        
        this.answerService.update(id,content);
        
        return "redirect:/question/list";
    }
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/vote/{id}")
    public String answerVote(Principal principal,@PathVariable("id") Integer id) {
        Answer answer = this.answerService.getAnswer(id);
        SiteUser siteUser = this.userService.getUser(principal.getName());
        this.answerService.vote(answer, siteUser);
        return String.format("redirect:/question/detail/%s#answer_%s",answer.getQuestion().getId(),answer.getId());
    }
    
    
    }

