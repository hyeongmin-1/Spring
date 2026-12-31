<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ include file="layout/header.jsp" %>
<h1>제품 목록</h1>
<div class="row my-3">
    <div class="col-6">
    </div>
    <div class="col-6">
        <div class="input-group">
            <input type="text" id="search_kw" class="form-control" value="<c:out value='${kw}' />">
            <button class="btn-outline-secondary" type="button" id="btn_search">검색</button>
        </div>
    </div>
</div>
<c:if test="${not empty kw}">
    <p>검색어 '<c:out value="${kw}" />'의 결과 ${paging.totalElements} 건</p>
</c:if>
<c:choose>
    <c:when test="${paging.isEmpty()}">
        <p>등록된 제품이 없습니다.</p>
    </c:when>        
        <c:otherwise>
        <div class="container-xl">
        <table class="table">
            <thead class="table-dark">
                <tr>
                    <th>게시글 번호</th>                            
                    <th>제품 이름</th>
                    <th>제품 가격</th>                            
                    <th>제품 소개</th>
                    <th>작성자</th>                    
                </tr>
            </thead>
            <tbody>
                <c:forEach var="product" items="${paging.content}" varStatus="loop">           
                    <tr>
                        <td>${paging.totalElements - (paging.number * paging.size) - loop.index}</td>                                
                        <td><a href="<c:url value='/product/detail/${product.id}'/>">${product.name}</a>
                            <c:if test="${fn:length(product.reviewList) > 0}">
                                <span class="text-danger small ms-2">${fn:length(product.reviewList)}</span>
                            </c:if></td>
                        <td><fmt:formatNumber value="${product.price}" pattern="#,##0"/>원</td>
                        <td>${product.description}</td>
                        <td><c:if test="${product.author != null}">
                                <c:out value="${product.author.username}" />
                            </c:if>
                        </td>                                
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        </div>
        </c:otherwise>
    </c:choose>
    <c:if test="${!paging.isEmpty()}">
        <ul class="pagination justify-content-center">
            <li class="page-item ${!paging.hasPrevious() ? 'disable' : ''}">
                <a class="page-link" href="javascript:void(0)" data-page="${paging.number - 1}"><span>이전</span></a>
            </li>
            <c:forEach var="page" begin="0" end="${paging.totalPages - 1}">
                <c:if test="${page >= paging.number - 5 and page <= paging.number + 5}">
                    <li class="page-item ${page == paging.number ? 'active' : ''}">
                        <a class="page-link" href="javascript:void(0)" data-page="${page}">${page}</a>
                    </li> 
                </c:if>
            </c:forEach>
            <li class="page-item ${!paging.hasNext() ? 'disable' : ''}">
                <a class="page-link" href="javascript:void(0)" data-page="${paging.number + 1}"><span>다음</span></a>
            </li>
        </ul>
    </c:if>
<div class="on">
    <p><a href="<c:url value='/product/create'/>"><button class="btn btn-primary" type="button">등록하기</button></a></p>            
</div>
<form action="${ctx}/product/list" method="get" id="searchform">
    <input type="hidden" id="kw" name="kw" value="<c:out value='${kw}'/>">
    <input type="hidden" id="page" name="page" value="${paging.number}">
</form>
<script type='text/javascript'>
    const page_elements = document.getElementsByClassName("page-link");
    Array.from(page_elements).forEach(function(element){
        element.addEventListener('click',function(){
            document.getElementById('page').value = this.dataset.page;
            document.getElementById('searchform').submit();
        });
    });
    const btn_search = document.getElementById("btn_search");
    btn_search.addEventListener('click',function(){
        document.getElementById('kw').value = document.getElementById('search_kw').value;
        document.getElementById('page').value = 0;
        document.getElementById('searchform').submit();
    })
</script>
<%@ include file="layout/footer.jsp" %>
   