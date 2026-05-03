<%@ taglib prefix="c"  uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<%@ include file="../header.jsp" %>

<div class="page-header">
    <h1>All Authors</h1>
    <a href="${pageContext.request.contextPath}/authors/new" class="btn btn-success">Add Author</a>
</div>

<div class="card">
    <c:choose>
        <c:when test="${not empty authors}">
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Name</th>
                        <th>Nationality</th>
                        <th>Bio</th>
                        <th>Books</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="a" items="${authors}" varStatus="s">
                        <tr>
                            <td style="color:#a0aec0;">${s.count}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/authors/${a.id}"
                                   style="color:#2b6cb0;font-weight:600;text-decoration:none;">
                                    ${a.fullName}
                                </a>
                            </td>
                            <td>${a.nationality}</td>
                            <td style="max-width:300px;color:#718096;font-size:0.85rem;">
                                <c:choose>
                                    <c:when test="${empty a.bio}">—</c:when>
                                    <c:when test="${fn:length(a.bio) > 80}">
                                        ${fn:substring(a.bio, 0, 80)}...
                                    </c:when>
                                    <c:otherwise>${a.bio}</c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                ${a.books.size()} book(s)
                            </td>
                            <td style="white-space:nowrap;">
                                <div style="display:flex;gap:0.25rem;">
                                    <a href="${pageContext.request.contextPath}/authors/edit/${a.id}"
                                       class="btn btn-warning btn-sm">Edit</a>
                                    <form action="${pageContext.request.contextPath}/authors/delete/${a.id}"
                                          method="post" style="margin:0;"
                                          onsubmit="return confirm('Delete this author and all their books?');">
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
                <p>No authors found. <a href="${pageContext.request.contextPath}/authors/new">Add one!</a></p>
            </div>
        </c:otherwise>
    </c:choose>
</div>

<%@ include file="../footer.jsp" %>
