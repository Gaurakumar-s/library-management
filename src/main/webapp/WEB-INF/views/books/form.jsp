<%@ taglib prefix="c"    uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ include file="../header.jsp" %>

<div class="page-header">
    <h1>${pageTitle}</h1>
    <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Back</a>
</div>

<div class="card" style="max-width:700px;">
    <c:set var="isEdit" value="${book.id != null}" />
    <c:choose>
        <c:when test="${isEdit}">
            <c:set var="actionUrl" value="${pageContext.request.contextPath}/books/update/${book.id}" />
        </c:when>
        <c:otherwise>
            <c:set var="actionUrl" value="${pageContext.request.contextPath}/books/save" />
        </c:otherwise>
    </c:choose>

    <form:form action="${actionUrl}" method="post" modelAttribute="book">

        <div class="form-group">
            <label for="title">Title <span style="color:#e53e3e">*</span></label>
            <form:input path="title" id="title" cssClass="form-control"
                        placeholder="e.g. The Great Gatsby"/>
            <form:errors path="title" cssClass="field-error"/>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label for="isbn">ISBN <span style="color:#e53e3e">*</span></label>
                <form:input path="isbn" id="isbn" cssClass="form-control"
                            placeholder="e.g. 978-0-7432-7356-5"/>
                <form:errors path="isbn" cssClass="field-error"/>
            </div>
            <div class="form-group">
                <label for="genre">Genre <span style="color:#e53e3e">*</span></label>
                <form:select path="genre" id="genre" cssClass="form-control">
                    <form:option value="" label="-- Select Genre --"/>
                    <form:option value="Fiction" label="Fiction"/>
                    <form:option value="Non-Fiction" label="Non-Fiction"/>
                    <form:option value="Fantasy" label="Fantasy"/>
                    <form:option value="Science Fiction" label="Science Fiction"/>
                    <form:option value="Mystery" label="Mystery"/>
                    <form:option value="Thriller" label="Thriller"/>
                    <form:option value="Romance" label="Romance"/>
                    <form:option value="Historical Fiction" label="Historical Fiction"/>
                    <form:option value="Dystopian Fiction" label="Dystopian Fiction"/>
                    <form:option value="Magical Realism" label="Magical Realism"/>
                    <form:option value="Literary Fiction" label="Literary Fiction"/>
                    <form:option value="Classic Fiction" label="Classic Fiction"/>
                    <form:option value="Classic Romance" label="Classic Romance"/>
                    <form:option value="Psychological Fiction" label="Psychological Fiction"/>
                    <form:option value="Autobiography" label="Autobiography"/>
                    <form:option value="Biography" label="Biography"/>
                    <form:option value="Self-Help" label="Self-Help"/>
                    <form:option value="Children" label="Children"/>
                    <form:option value="Other" label="Other"/>
                </form:select>
                <form:errors path="genre" cssClass="field-error"/>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label for="publicationYear">Publication Year <span style="color:#e53e3e">*</span></label>
                <form:input path="publicationYear" id="publicationYear" type="number"
                            cssClass="form-control" placeholder="e.g. 2001"/>
                <form:errors path="publicationYear" cssClass="field-error"/>
            </div>
            <div class="form-group">
                <label for="price">Price ($)</label>
                <form:input path="price" id="price" type="number" step="0.01"
                            cssClass="form-control" placeholder="e.g. 14.99"/>
                <form:errors path="price" cssClass="field-error"/>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label for="authorId">Author <span style="color:#e53e3e">*</span></label>
                <form:select path="author.id" id="authorId" cssClass="form-control">
                    <form:option value="" label="-- Select Author --"/>
                    <c:forEach var="a" items="${authors}">
                        <form:option value="${a.id}" label="${a.fullName}"/>
                    </c:forEach>
                </form:select>
            </div>
            <div class="form-group">
                <label>In Stock</label>
                <div style="display:flex;align-items:center;gap:0.75rem;margin-top:0.5rem;">
                    <form:checkbox path="inStock" id="inStock"/>
                    <label for="inStock" style="font-weight:400;margin-bottom:0;">Available in library</label>
                </div>
            </div>
        </div>

        <div style="display:flex;gap:0.75rem;margin-top:0.5rem;">
            <button type="submit" class="btn btn-success">
                ${isEdit ? 'Update Book' : 'Add Book'}
            </button>
            <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Cancel</a>
        </div>

    </form:form>
</div>

<%@ include file="../footer.jsp" %>
