package com.mysite.sbb;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.mysite.sbb.question.QuestionService;


@SpringBootTest
class SbbApplicationTests {

	/*@Autowired
	private QuestionRepository questionRepository;
	@Autowired
	private AnswerRepository answerRepository;*/
	@Autowired
	private QuestionService questionService;
	
	//@Transactional
	@Test
	void testJpa() {
	/*Question q1 = new Question();
	q1.setSubject("sbb가 무엇인가요?");
	q1.setContent("sbb에 대해서 알고 싶습니다.");
	q1.setCreateDate(LocalDateTime.now());
	this.questionRepository.save(q1);

	Question q2 = new Question();
	q2.setSubject("스프링 부트 모델 질문입니다.");
	q2.setContent("id는 자동으로 생성되나요?");
	q2.setCreateDate(LocalDateTime.now());
	this.questionRepository.save(q2);

	Question q3 = new Question();
	q3.setSubject("miso에 대해 알고 싶습니다.");
	q3.setContent("그런데 miso가 무엇인가요?");
	q3.setCreateDate(LocalDateTime.now());
	this.questionRepository.save(q3);*/

	/*List<Question> all = this.questionRepository.findAll();
	assertEquals(11, all.size());

	Question q = all.get(0);
	assertEquals("sbb가 무엇인가요?", q.getSubject());*/
	
	/*Optional<Question> oq = this.questionRepository.findById(7);
	if(oq.isPresent()){
		Question q = oq.get();
		assertEquals("sbb가 무엇인가요?", q.getSubject());
		System.out.println("검증 성공 - 조회된 제목: " + q.getSubject());
	}*/

	/*Question q = this.questionRepository.findBySubject("miso에 대해 알고 싶습니다.");
	assertEquals(11, q.getId());*/
	
	/*Question q = this.questionRepository.findBySubjectAndContent("miso에 대해 알고 싶습니다.", "그런데 miso가 무엇인가요?");
	assertEquals(3, q.getId());*/

	/*List<Question> qlist = this.questionRepository.findBySubjectLike("%sbb%");
	Question q = qlist.get(0);
	assertEquals("sbb가 무엇인가요?", q.getSubject());*/

	/*Optional<Question> oq = this.questionRepository.findById(1);
	assertTrue(oq.isPresent());
	Question q = oq.get();
	//q.setSubject("수정된 제목");
	q.setContent("CONTENT 변경");	
	this.questionRepository.save(q);*/

	/*assertEquals(3, this.questionRepository.count());
	Optional<Question> oq = this.questionRepository.findById(1);
	assertTrue(oq.isPresent());
	Question q = oq.get();
	this.questionRepository.delete(q);
	assertEquals(2, this.questionRepository.count());*/

	/*Optional<Question> oq = this.questionRepository.findById(2);
	assertTrue(oq.isPresent());
	Question q = oq.get();

	Answer a = new Answer();
	a.setContent("네 자동으로 생성됩니다.");
	a.setQuestion(q);
	a.setCreateDate(LocalDateTime.now());
	this.answerRepository.save(a);*/

	/*Optional<Answer> oa = this.answerRepository.findById(1);
	assertTrue(oa.isPresent());
	Answer a = oa.get();
	assertEquals(2, a.getQuestion().getId());*/

	/*Optional<Question> oq = this.questionRepository.findById(2);
	assertTrue(oq.isPresent());
	Question q = oq.get();
	//여기서 작업이 끝남. 
	List<Answer> answerList = q.getAnswerList();
	//이걸 실행하면 null값이 들어감
	assertEquals(1, answerList.size());
	assertEquals("네 자동으로 생성됩니다.", answerList.get(0).getContent());*/

	/*for(int i = 1 ; i <= 300; i++){
		String subject = String.format("테스트 데이터 입니다:[%30d]",i);
		String content = "내용무";
		this.questionService.create(subject,content);
	}*/

}

}
