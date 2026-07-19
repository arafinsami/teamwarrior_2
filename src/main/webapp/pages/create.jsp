<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<c:set var="path" value="${pageContext.request.contextPath}"/>

<!DOCTYPE html>
<html>
<head>
    <title>${pageTitle}</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">
            <div class="card shadow">
                <div class="card-header bg-success text-white">
                    <h4 class="mb-0">${pageTitle}</h4>
                </div>
                <div class="card-body">
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger">
                                ${error}
                        </div>
                    </c:if>
                    <form action="${path}/save" method="post">
                        <div class="mb-3">
                            <label class="form-label">Country Name</label>
                            <input
                                    type="text"
                                    name="countryName"
                                    class="form-control"
                                    placeholder="Enter country name"
                                    required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Continent</label>
                            <input
                                    type="text"
                                    name="continent"
                                    class="form-control"
                                    placeholder="Enter continent"
                                    required>
                        </div>
                        <div class="d-flex justify-content-between">
                            <a href="${path}/" class="btn btn-secondary">Back</a>
                            <button type="submit" class="btn btn-success">Save Country</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>