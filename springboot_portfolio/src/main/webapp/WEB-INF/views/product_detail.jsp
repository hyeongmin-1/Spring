<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="/WEB-INF/views/layout/header.jsp" %>
<div class="container my-5">   
        <h2 class="border-bottom py-2" ><c:out value="${product.name}" /></h2>
        <div class="card-my-3">
            <div><h5>제품 등록일 : ${product.createDate}</h5></div>                
                <h2 class="fw-bold text-primary mb-0 text-end" ><fmt:formatNumber value="${product.price}" pattern="#,##0"/>원</h2>
            </div>         
        <div class="card my-3">                      
            <div class="card-body">
                <div class="card-text">${commonUtil.markdown(product.description)}</div>
            </div>
                <div class="d-flex justify-content-end">
                    <div class="badge bg-light text-dark p-2 text-start">
                        <div class="mb-2">
                            <c:if test="${product.author != null}">
                                <c:out value="${product.author.username}"/>
                            </c:if>
                        </div>
                        <div>${product.modifyDate}</div>                                                
                    </div>                     
                </div>                
                <div class="my-3 ps-2">
                    <a href="javascript:void(0);" class="recommend btn btn-outline-secondary" data-uri="${ctx}/product/vote/${product.id}">추천
                        <span class="badge rounded-pill bg-success">${fn:length(product.voter)}</span></a>
                    <c:if test="${pageContext.request.userPrincipal != null and product.author != null and pageContext.request.userPrincipal.name == product.author.username}">
                        <a href="${ctx}/product/modify/${product.id}" class="btn btn-sm btn-outline-secondary">수정</a>
                        <a href="javascript:void(0);" data-uri="${ctx}/product/delete/${product.id}" class="delete btn btn-sm btn-outline-secondary">삭제</a>
                    </c:if>
                </div>                            
            </div>        
        <h5 class="border-bottom my-3 py-2">${fn:length(product.reviewList)}개의 리뷰가 있습니다.</h5>
          <c:forEach var="review" items="${product.reviewList}" >
            <a id="review_${review.id}"></a>
            <div class="card my-3">
            <div class="card-body">
                <div class="card-text">${commonUtil.markdown(review.description)}</div>
                <div class="d-flex justify-content-end">
                    <div class="badge bg-light text-dark p-2 text-start">
                        <div class="mb-2">
                            <c:if test="${review.author != null}">
                                <c:out value="${review.author.username}" />
                            </c:if>
                            <div>${review.modifyDate}</div>
                        </div>
                    </div>                    
                </div>
                <div class="my-3">
                    <a href="javascript:void(0);" class="recommend btn btn-outline-secondary" data-uri="${ctx}/reivew/vote/${review.id}">추천
                        <span class="badge rounded-pill bg-success">${fn:length(review.voter)}</span></a>
                    <c:if test="${pageContext.request.userPrincipal != null and review.author != null and pageContext.request.userPrincipal.name == review.author.username}">
                        <a href="${ctx}/review/modify/${review.id}" class="btn btn-sm btn-outline-secondary">수정</a>
                        <a href="javascript:void(0);" data-uri="${ctx}/review/delete/${review.id}" class="delete btn btn-sm btn-outline-secondary">삭제</a>
                    </c:if>
                </div>    
            </div>
            </div>
          </c:forEach>     
        <form:form action="${ctx}/review/create/${product.id}" modelAttribute="reviewForm" method="post" cssClass="my-3">
            <%@ include file="errors.jsp" %>
                <sec:authorize access="isAnonymous()">
                    <form:textarea path="description" disabled="true" cssClass="form-control" rows="5"/>
                </sec:authorize>
                <sec:authorize access="isAuthenticated()">
                    <form:textarea path="description" cssClass="form-control" rows="4" placeholder="리뷰를 등록해보세요" />
                </sec:authorize>
            <div class="text-end">            
                <input type="submit" value="리뷰 등록" class="btn btn-primary my-2">
            </div>
        </form:form>
  </div>
  <script type='text/javascript'>
    const delete_elements = document.getElementsByClassName("delete");
    Array.from(delete_elements).forEach(function(element){
        element.addEventListener('click',function(){
            if(confirm("정말로 삭제하시겠습니까?")){
                location.href = this.dataset.uri;
            };
        });
    });
    const recommend_elements = document.getElementsByClassName("recommend");
    Array.from(recommend_elements).forEach(function(element){
        element.addEventListener('click',function(){
            if(confirm("정말로 추천하시겠습니까?")){
                location.href = this.dataset.uri;
            };
        });
    });
  </script>
  <%@ include file="layout/footer.jsp" %>