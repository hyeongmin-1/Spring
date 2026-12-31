<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ko">
    <head>
        <meta charset="UTF-8">
        <title>질문 수정</title>
    </head>
    <body>
        <div class="container">
            <h5 class="my-3 border-bottom pb-2">답변 수정</h5>
            <form:form modelAttribute="answerForm" method="post">
                <jsp:include page="/WEB-INF/views/form_errors.jsp">
                    <jsp:param name="formName" value="answerForm" />
                </jsp:include>
                <div class="mb-3">
                    <label for="content" class="form-label">내용</label>
                    <form:textarea path="content" class="form-control" rows="10" />
                    <input type="submit" value="수정하기" class="btn btn-primary my-2">
                </div>
            </form:form>
        </div>
        
    </body>
</html>
