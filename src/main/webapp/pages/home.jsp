<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="path" value="${pageContext.request.contextPath}"/>

<!DOCTYPE html>
<html>
<head>
    <title>Country List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="container mt-5">
    <form action="${path}/" method="get" class="row g-3 mb-4">
        <div class="col-md-4">
            <input
                    type="text"
                    class="form-control"
                    name="country"
                    value="${country}"
                    placeholder="Search by Country">
        </div>
        <div class="col-md-4">
            <input
                    type="text"
                    class="form-control"
                    name="continent"
                    value="${continent}"
                    placeholder="Search by Continent">
        </div>
        <div class="col-md-4 ">
            <button type="submit" class="btn btn-primary">
                Search
            </button>
            <a href="${path}/" class="btn btn-secondary">
                Clear
            </a>
        </div>
    </form>
    <c:if test="${not empty error}">
        <div class="alert alert-danger">
                ${error}
        </div>
    </c:if>
    <div class="d-flex justify-content-end mb-3">
        <a href="${path}/save" class="btn btn-success">
            Add Country
        </a>
    </div>
    <table class="table table-bordered table-hover">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Country</th>
            <th>Continent</th>
            <th width="280">Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach items="${countries}" var="country">
            <tr>
                <td>${country.countryId}</td>
                <td>${country.countryName}</td>
                <td>${country.continent}</td>
                <td>
                    <a href="${path}/details?countryId=${country.countryId}"
                       class="btn btn-info btn-sm">
                        Details
                    </a>
                    <a href="${path}/update?countryId=${country.countryId}"
                       class="btn btn-warning btn-sm">
                        Update
                    </a>
                    <form action="${path}/delete"
                          method="post"
                          class="d-inline">
                        <input type="hidden"
                               name="countryId"
                               value="${country.countryId}">
                        <button type="button"
                                class="btn btn-danger btn-sm"
                                data-bs-toggle="modal"
                                data-bs-target="#deleteModal${country.countryId}">
                            Delete
                        </button>
                        <div class="modal fade"
                             id="deleteModal${country.countryId}"
                             tabindex="-1">
                            <div class="modal-dialog modal-dialog-centered">
                                <div class="modal-content">
                                    <div class="modal-header bg-danger text-white">
                                        <h5 class="modal-title">
                                            Delete Country
                                        </h5>
                                        <button type="button"
                                                class="btn-close btn-close-white"
                                                data-bs-dismiss="modal"></button>
                                    </div>
                                    <div class="modal-body">
                                        Are you sure you want to delete
                                        <strong>${country.countryName}</strong>?
                                    </div>
                                    <div class="modal-footer">
                                        <button type="button"
                                                class="btn btn-secondary"
                                                data-bs-dismiss="modal">
                                            Cancel
                                        </button>
                                        <button type="submit"
                                                class="btn btn-danger">
                                            Delete
                                        </button>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </form>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty countries}">
            <tr>
                <td colspan="4" class="text-center">
                    No data found.
                </td>
            </tr>
        </c:if>
        </tbody>
    </table>
    <c:if test="${totalPages > 0}">
        <nav>
            <ul class="pagination justify-content-center">
                <li class="page-item ${currentPage == 0 ? 'disabled' : ''}">
                    <a class="page-link"
                       href="${path}/?page=${currentPage-1}&country=${country}&continent=${continent}">
                        Previous
                    </a>
                </li>
                <c:forEach begin="0" end="${totalPages-1}" var="i">
                    <li class="page-item ${currentPage == i ? 'active' : ''}">
                        <a class="page-link"
                           href="${path}/?page=${i}&country=${country}&continent=${continent}">
                                ${i + 1}
                        </a>
                    </li>
                </c:forEach>
                <li class="page-item ${currentPage == totalPages-1 ? 'disabled' : ''}">
                    <a class="page-link"
                       href="${path}/?page=${currentPage+1}&country=${country}&continent=${continent}">
                        Next
                    </a>
                </li>

            </ul>
        </nav>
    </c:if>
    <div class="text-center mt-3">
        <strong>Total Records:</strong> ${totalRecords}
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
