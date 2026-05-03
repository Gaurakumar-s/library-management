<%@ taglib prefix="c"   uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ include file="../header.jsp" %>

<div class="page-header">
    <h1>${author.fullName}</h1>
    <div style="display:flex;gap:0.5rem;">
        <a href="${pageContext.request.contextPath}/authors/edit/${author.id}" class="btn btn-warning">Edit</a>
        <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">Back</a>
    </div>
</div>

<div class="card" style="max-width:700px;">
    <table style="width:auto;">
        <tr>
            <td style="font-weight:700;color:#4a5568;padding-right:2rem;padding-bottom:0.75rem;">Full Name</td>
            <td>${author.fullName}</td>
        </tr>
        <tr>
            <td style="font-weight:700;color:#4a5568;padding-bottom:0.75rem;">Nationality</td>
            <td>${author.nationality}</td>
        </tr>
        <tr>
            <td style="font-weight:700;color:#4a5568;padding-bottom:0.75rem;">Biography</td>
            <td style="color:#718096;">
                <c:choose>
                    <c:when test="${empty author.bio}"><em>No biography available.</em></c:when>
                    <c:otherwise>${author.bio}</c:otherwise>
                </c:choose>
            </td>
        </tr>
        <tr>
            <td style="font-weight:700;color:#4a5568;">Books</td>
            <td>${author.books.size()} book(s)</td>
        </tr>
    </table>
</div>

<c:if test="${not empty author.books}">
<div class="card">
    <h2 style="font-size:1.1rem;color:#2b6cb0;margin-bottom:1rem;">Books by ${author.fullName}</h2>
    <table>
        <thead>
            <tr><th>Title</th><th>ISBN</th><th>Genre</th><th>Year</th><th>Price</th><th>In Stock</th></tr>
        </thead>
        <tbody>
            <c:forEach var="b" items="${author.books}">
                <tr>
                    <td><strong>${b.title}</strong></td>
                    <td style="color:#a0aec0;font-size:0.85rem;">${b.isbn}</td>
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
</div>
</c:if>

<%@ include file="../footer.jsp" %>
