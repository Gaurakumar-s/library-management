<%@ taglib prefix="c"    uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="../header.jsp" %>

<div class="page-header">
    <h1>${pageTitle}</h1>
    <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">Back</a>
</div>

<div class="card" style="max-width:650px;">
    <c:set var="isEdit" value="${author.id != null}"/>
    <c:choose>
        <c:when test="${isEdit}">
            <c:set var="actionUrl" value="${pageContext.request.contextPath}/authors/update/${author.id}" />
        </c:when>
        <c:otherwise>
            <c:set var="actionUrl" value="${pageContext.request.contextPath}/authors/save" />
        </c:otherwise>
    </c:choose>

    <form:form action="${actionUrl}" method="post" modelAttribute="author">

        <div class="form-row">
            <div class="form-group">
                <label for="firstName">First Name <span style="color:#e53e3e">*</span></label>
                <form:input path="firstName" id="firstName" cssClass="form-control"
                            placeholder="e.g. George"/>
                <form:errors path="firstName" cssClass="field-error"/>
            </div>
            <div class="form-group">
                <label for="lastName">Last Name <span style="color:#e53e3e">*</span></label>
                <form:input path="lastName" id="lastName" cssClass="form-control"
                            placeholder="e.g. Orwell"/>
                <form:errors path="lastName" cssClass="field-error"/>
            </div>
        </div>

        <div class="form-group">
            <label for="nationality">Nationality</label>
            <form:input path="nationality" id="nationality" cssClass="form-control"
                        placeholder="e.g. British"/>
            <form:errors path="nationality" cssClass="field-error"/>
        </div>

        <div class="form-group">
            <label for="bio">Biography</label>
            <form:textarea path="bio" id="bio" cssClass="form-control"
                           rows="4" placeholder="Brief biography of the author..."/>
            <form:errors path="bio" cssClass="field-error"/>
        </div>

        <div style="display:flex;gap:0.75rem;margin-top:0.5rem;">
            <button type="submit" class="btn btn-success">
                ${isEdit ? 'Update Author' : 'Add Author'}
            </button>
            <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">Cancel</a>
        </div>

    </form:form>
</div>

<%@ include file="../footer.jsp" %>
