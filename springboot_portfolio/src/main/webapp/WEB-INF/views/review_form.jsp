<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="layout/header.jsp" %>
<div class="container">
    <h5 class="my-3 border-bottom pb-2">답변 수정</h5>
    <form:form modelAttribute="reviewForm" method="post">
        <jsp:include page="/WEB-INF/views/errors.jsp">
            <jsp:param name="formName" value="reviewForm" />
        </jsp:include>
        <div class="mb-3">
            <label for="description" class="form-label">내용</label>
            <form:textarea path="description" class="form-control" rows="10" />
            <input type="submit" value="수정하기" class="btn btn-primary my-2">
        </div>
    </form:form>
</div>
<%@ include file="layout/footer.jsp" %>

