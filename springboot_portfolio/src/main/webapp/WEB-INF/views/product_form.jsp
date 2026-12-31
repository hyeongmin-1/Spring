<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="layout/header.jsp" %>
<div class="container my-5">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <h3 class="mb-3">제품 등록</h3>    
                <form:form modelAttribute="productForm" method="post">
                    <input type="hidden" name="${_csrf.parameterName}"value="${_csrf.token}"/>
                    <div class="mb-3">
                        <label class="form-label fw-semibold">제품 이름</label>
                        <input type="text" name="name" class="form-control form-control">
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-semibold">제품 가격</label>
                            <div class="input-group input-group">
                                <input type="number" name="price" class="form-control" min="0">
                            </div>
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-semibold">제품 소개</label>
                            <textarea name="description" class="form-control" rows="5"></textarea>
                    </div>
                    <div class="d-grid">
                        <button type="submit" class="btn btn-primary btn">등록하기</button>
                    </div>
                </form:form>
                </div>
            </div>
        </div>
    </div>
</div>

<%@ include file="layout/footer.jsp" %>