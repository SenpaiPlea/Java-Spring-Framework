<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout History - Movie Checkout System</title>
<link rel="stylesheet" href="<c:url value='/resources/css/style.css'/>">
</head>
<body>
    <jsp:include page="/views/fragments/header.jsp">
        <jsp:param name="returnTo" value="/checkout/history" />
    </jsp:include>

    <main>
        <h2>Checkout History for
            <c:out value="${activeCustomer.fname} ${activeCustomer.lname}"/></h2>

        <table>
            <thead>
                <tr>
                    <th>Movie</th>
                    <th>Checked Out</th>
                    <th>Returned</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="checkout" items="${checkouts}">
                    <tr>
                        <td><c:out value="${checkout.movie.title}"/></td>
                        <td>${checkout.checkoutDate}</td>
                        <td>
                            <c:choose>
                                <c:when test="${empty checkout.returnDate}">
                                    <span class="badge">Still checked out</span>
                                </c:when>
                                <c:otherwise>${checkout.returnDate}</c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty checkouts}">
                    <tr><td colspan="3" class="empty">No checkouts yet.</td></tr>
                </c:if>
            </tbody>
        </table>
    </main>
</body>
</html>