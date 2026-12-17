<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Movies - Movie Checkout System</title>
<link rel="stylesheet" href="<c:url value='/resources/css/style.css'/>">
</head>
<body>
    <jsp:include page="/views/fragments/header.jsp" />

    <main>
        <c:if test="${not empty message}">
            <div class="alert success"><c:out value="${message}"/></div>
        </c:if>
        <c:if test="${not empty error}">
            <div class="alert error"><c:out value="${error}"/></div>
        </c:if>

        <p class="subtitle">
            Browsing as <strong><c:out value="${activeCustomer.fname} ${activeCustomer.lname}"/></strong>
        </p>

        <!-- Search -->
        <form action="<c:url value='/movies/homepage'/>" method="get" class="search-form">
            <input type="text" name="keyword" value="<c:out value='${keyword}'/>"
                   placeholder="Search by title or description">
            <button type="submit">Search</button>
            <c:if test="${not empty keyword}">
                <a href="<c:url value='/movies/homepage'/>">Clear</a>
            </c:if>
        </form>

        <!-- Movie list -->
        <table>
            <thead>
                <tr>
                    <th>Title</th>
                    <th>Description</th>
                    <th>Available</th>
                    <th></th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="movie" items="${movies}">
                    <tr>
                        <td><c:out value="${movie.title}"/></td>
                        <td><c:out value="${movie.description}"/></td>
                        <td>${movie.copies}</td>
                        <td>
                            <c:choose>
                                <c:when test="${openMovieIds.contains(movie.idmovie)}">
                                    <form action="<c:url value='/checkout/return'/>" method="post">
                                        <input type="hidden" name="idmovie" value="${movie.idmovie}">
                                        <button type="submit" class="btn-return">Return</button>
                                    </form>
                                </c:when>
                                <c:when test="${movie.copies > 0}">
                                    <form action="<c:url value='/checkout/checkout'/>" method="post">
                                        <input type="hidden" name="idmovie" value="${movie.idmovie}">
                                        <button type="submit">Check Out</button>
                                    </form>
                                </c:when>
                                <c:otherwise>
                                    <span class="unavailable">Unavailable</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty movies}">
                    <tr><td colspan="4" class="empty">No movies found.</td></tr>
                </c:if>
            </tbody>
        </table>

        <!-- Add movie -->
        <h2>Add a Movie</h2>
        <c:url var="addMovieUrl" value="/movies/addMovie"/>
        <form:form action="${addMovieUrl}" modelAttribute="newMovie" method="post" cssClass="add-form">
            <label>Title</label>
            <form:input path="title" required="required" maxlength="100"/>
            <label>Description</label>
            <form:textarea path="description" rows="3" maxlength="500"/>
            <label>Copies</label>
            <form:input path="copies" type="number" min="1" required="required"/>
            <button type="submit">Add Movie</button>
        </form:form>
    </main>
</body>
</html>