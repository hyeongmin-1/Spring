<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ include file="/WEB-INF/views/layout/header.jsp" %>

<!DOCTYPE html>
<html lang="ko">
    <head>        
        <meta charset="UTF-8"/>
        <title>질문 목록</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB" crossorigin="anonymous">
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/js/bootstrap.bundle.min.js" integrity="sha384-FKyoEForCGlyvwx9Hj09JcYn3nv7wiPVlz7YYwJrWVcXK/BmnVDxM+D2scQbITxI" crossorigin="anonymous"></script>
        <style>
            table{
                width: 100%;
                border-collapse: collapse;
                margin-top:20px;
                
            } 
            th,td{                
                padding: 12px;
                text-align: center;
            }
            h1{
                text-align: center;
            }
        </style>       
    </head>
    <body>
        <h1>게시글</h1>
        <div class="container-xl">
            <div class="row my-3">
                <div class="col-6">
                    <a href="${ctx}/question/create" class="btn btn-primary">질문 등록하기</a>
                </div>
                <div class="col-6">
                    <div class="input-group">
                        <input type="text" id="search_kw" class="form-control" value="<c:out value='${kw}'/>">
                        <button class="btn btn-outline-secondary" type="button" id="btn_search">찾기</button>
                    </div>
                </div>
            </div>
        <table class="table"> 
            <thead class="table-dark">
                <tr class="text-center">
                    <th>번호</th>
                    <th>ID</th>
                    <th>제목</th>
                    <th>내용</th>
                    <th>작성자</th>
                    <th>작성일시</th>                    
                </tr>        
            </thead>
            <tbody>
                <c:forEach var="question" items="${paging.content}" varStatus="loop">
                    <tr class="text-center">
                        <td>${paging.totalElements - (paging.number * paging.size) - loop.index}</td>
                        <td>${question.id}</td>
                        <td class="text-start"><a href="<c:url value='/question/detail/${question.id}'/>">${question.subject}</a>
                            <c:if test="${fn:length(question.answerList) > 0}">
                                <span class="text-danger small ms-2">${fn:length(question.answerList)}</span>
                            </c:if>
                        </td>                        
                        <td>${question.content}</td>
                        <td><c:if test="${question.author != null}">
                            <c:out value="${question.author.username}" /></c:if></td>
                        <td>${question.createDate}</td>                        
                    </tr>
                </c:forEach>                
            </tbody>
        </table>
        <c:if test="${!paging.isEmpty()}">
            <ul class="pagination justify-content-center">
                <li class="page-item ${!paging.hasPrevious() ? 'disabled': ''}">
                    <a class="page-link" href="javascipt:void(0)" date-page="${paging.number - 1}"><span>이전</span></a>
                </li>
                <c:forEach var="page" begin="0" end="${paging.totalPages - 1}">
                    <c:if test="${page >= paging.number - 5 and page <= paging.number + 5}">
                        <li class="page-item ${page == paging.number ? 'active' : ''}">
                            <a class="page-link" href="javascript:void(0)" data-page="${page}">${page}</a>
                        </li>
                    </c:if>
                </c:forEach>
                <li class="page-item ${!paging.hasNext() ? 'disabled' : ''}">
                    <a class="page-link" href="javascript:void(0)" data-page="${paging.number + 1}"><span>다음</span></a>
                </li>                
            </ul>
        </c:if>
        
        <form action="${ctx}/question/list" method="get" id="searchForm">
            <input type="hidden" id="kw" name="kw" value="<c:out value='${kw}' />">
            <input type="hidden" id="page" name="page" value="${paging.number}"> 
        </form>    
    </div>
    <script type='text/javascript'>
        const page_elements = document.getElementsByClassName("page-link");
        Array.from(page_elements).forEach(function(element){
            element.addEventListener('click',function(){
                document.getElementById('page').value = this.dataset.page;
                document.getElementById('searchForm').submit();
            });
        });
        const btn_search = document.getElementById("btn_search");
        btn_search.addEventListener('click',function(){
            document.getElementById('kw').value = document.getElementById('search_kw').value;
            document.getElementById('page').value = 0;
            document.getElementById('searchForm').submit();
        });        
    </script>        
<%@ include file="layout/footer.jsp" %>