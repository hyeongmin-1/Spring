package com.mysite.sbb.question;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import com.mysite.sbb.answer.Answer;
import com.mysite.sbb.user.SiteUser;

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
/*@Entity선언을 하면 스프링 부트가 클래스를 엔티티로 인식함
그럼 id,subject,content,createDate 필드 구성해줌.
＊엔티티 속성 <-> 테이블 열 : 질문 답변 엔티티의 속성이 각 테이블의 열로 매핑되기 때문에
필수 속성을 정의해줘야함

@Id 는 id 속성을 기본키로 지정해 "데이터 중복방지"
@GeneratedValue 는 저장시 고유 번호를 "자동" 생성
GenerationType.IDENTITY는 해당 속성만 "순차적"으로 번호 증가함*/

public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 200)
    private String subject;

    @Column(length = 200)
    private String content;
    
    private LocalDateTime createDate;

    @OneToMany(mappedBy = "question", cascade = CascadeType.REMOVE)
    private List<Answer> answerList;

    @ManyToOne
    private SiteUser author;

    private LocalDateTime modifyDate;
    
    @ManyToMany
    Set<SiteUser> voter;
}
