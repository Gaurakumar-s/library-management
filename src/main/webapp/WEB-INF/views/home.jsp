<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ include file="header.jsp" %>

<div class="page-header">
    <h1>Library Dashboard</h1>
</div>

<!-- Stats -->
<div class="stats-grid">
    <div class="stat-card blue">
        <div class="stat-number">${totalBooks}</div>
        <div class="stat-label">Total Books</div>
    </div>
    <div class="stat-card green">
        <div class="stat-number">${totalAuthors}</div>
        <div class="stat-label">Total Authors</div>
    </div>
    <div class="stat-card purple">
        <div class="stat-number">${totalBooks + totalAuthors}</div>
        <div class="stat-label">Total Records</div>
    </div>
</div>

<!-- Quick Actions -->
<div class="card">
    <h2 style="font-size:1.1rem;color:#2b6cb0;margin-bottom:1rem;">Quick Actions</h2>
    <div style="display:flex;gap:0.75rem;flex-wrap:wrap;">
        <a href="${pageContext.request.contextPath}/books/new"   class="btn btn-primary">Add Book</a>
        <a href="${pageContext.request.contextPath}/authors/new" class="btn btn-success">Add Author</a>
        <a href="${pageContext.request.contextPath}/books"       class="btn btn-secondary">View All Books</a>
        <a href="${pageContext.request.contextPath}/authors"     class="btn btn-secondary">View All Authors</a>
    </div>
</div>

<!-- Recent Books (INNER JOIN data) -->
<div class="card">
    <h2 style="font-size:1.1rem;color:#2b6cb0;margin-bottom:1rem;">Recent Books</h2>
    <c:choose>
        <c:when test="${not empty recentBooks}">
            <table>
                <thead>
                    <tr>
                        <th>Title</th>
                        <th>Author</th>
                        <th>Genre</th>
                        <th>Year</th>
                        <th>Price</th>
                        <th>In Stock</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="b" items="${recentBooks}">
                        <tr>
                            <td><strong>${b.bookTitle}</strong></td>
                            <td>
                                <a href="${pageContext.request.contextPath}/authors/${b.authorId}"
                                   style="color:#007bff;text-decoration:none;">
                                    ${b.authorFullName}
                                </a>
                            </td>
                            <td>${b.genre}</td>
                            <td>${b.publicationYear}</td>
                            <td>$<fmt:formatNumber value="${b.price}" pattern="0.00"/></td>
                            <td>
                                <c:choose>
                                    <c:when test="${b.inStock}">Yes</c:when>
                                    <c:otherwise>No</c:otherwise>
                                </c:choose>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:when>
        <c:otherwise>
            <div class="empty-state"><p>No books yet. <a href="${pageContext.request.contextPath}/books/new">Add one!</a></p></div>
        </c:otherwise>
    </c:choose>
</div>

<%@ include file="footer.jsp" %>
