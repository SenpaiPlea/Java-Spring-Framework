<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<header class="topbar">
    <h1>Movie Checkout System</h1>
    <nav>
        <a href="<c:url value='/movies/homepage'/>">Movies</a>
        <a href="<c:url value='/checkout/history'/>">Checkout History</a>
    </nav>
    <form action="<c:url value='/customers/switch'/>" method="post" class="switcher">
        <input type="hidden" name="returnTo" value="<c:out value='${param.returnTo}'/>">
        <label for="idcustomer">Customer:</label>
        <select name="idcustomer" id="idcustomer" onchange="this.form.submit()">
            <c:forEach var="customer" items="${customers}">
                <option value="${customer.idcustomer}"
                    ${customer.idcustomer == activeCustomer.idcustomer ? 'selected' : ''}>
                    <c:out value="${customer.fname} ${customer.lname}"/>
                </option>
            </c:forEach>
        </select>
    </form>
</header>