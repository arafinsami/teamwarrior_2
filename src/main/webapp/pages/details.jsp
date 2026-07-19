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
                <div class="card-header bg-info text-white">
                    <h4 class="mb-0">
                        Country Details
                    </h4>
                </div>
                <div class="card-body">
                    <table class="table table-bordered">
                        <tr>
                            <th width="35%">ID</th>
                            <td>${country.countryId}</td>
                        </tr>
                        <tr>
                            <th>Country Name</th>
                            <td>${country.countryName}</td>
                        </tr>
                        <tr>
                            <th>Continent</th>
                            <td>${country.continent}</td>
                        </tr>
                    </table>
                    <div class="d-flex justify-content-between mt-4">
                        <a href="${path}/"
                           class="btn btn-secondary">
                            Back
                        </a>
                        <a href="${path}/update?countryId=${country.countryId}"
                           class="btn btn-warning">
                            Update
                        </a>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
