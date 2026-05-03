<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ include file="../header.jsp" %>

<div class="page-header">
    <h1>All Books</h1>
    <a href="${pageContext.request.contextPath}/books/new" class="btn btn-primary">Add Book</a>
</div>

<div class="card">
    <p style="font-size:0.8rem;color:#718096;margin-bottom:1rem;">
        Data fetched via <strong>INNER JOIN</strong> between Books and Authors tables.
    </p>
    <c:choose>
        <c:when test="${not empty books}">
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Title</th>
                        <th>Author</th>
                        <th>Nationality</th>
                        <th>Genre</th>
                        <th>Year</th>
                        <th>Price</th>
                        <th>In Stock</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="b" items="${books}" varStatus="s">
                        <tr>
                            <td style="color:#a0aec0;">${s.count}</td>
                            <td><strong>${b.bookTitle}</strong><br>
                                <small style="color:#a0aec0;">ISBN: ${b.isbn}</small></td>
                            <td>
                                <a href="${pageContext.request.contextPath}/authors/${b.authorId}"
                                   style="color:#007bff;text-decoration:none;">
                                    ${b.authorFullName}
                                </a>
                            </td>
                            <td>${b.nationality}</td>
                            <td>${b.genre}</td>
                            <td>${b.publicationYear}</td>
                            <td><strong>$<fmt:formatNumber value="${b.price}" pattern="0.00"/></strong></td>
                            <td>
                                <c:choose>
                                    <c:when test="${b.inStock}">Yes</c:when>
                                    <c:otherwise>No</c:otherwise>
                                </c:choose>
                            </td>
                            <td style="white-space:nowrap;">
                                <div style="display:flex;gap:0.25rem;">
                                    <a href="${pageContext.request.contextPath}/books/edit/${b.bookId}"
                                       class="btn btn-warning btn-sm">Edit</a>
                                    <form action="${pageContext.request.contextPath}/books/delete/${b.bookId}"
                                          method="post" style="margin:0;"
                                          onsubmit="return confirm('Delete this book?');">
                                        <button type="submit" class="btn btn-danger btn-sm">Del</button>
                                    </form>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:when>
        <c:otherwise>
            <div class="empty-state">
                <p>No books found. <a href="${pageContext.request.contextPath}/books/new">Add a book!</a></p>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<%@ include file="../footer.jsp" %>
