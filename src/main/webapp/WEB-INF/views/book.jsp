<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Book</title>
    <link rel="stylesheet" href="">
    <link rel="stylesheet" href="<c:url value='/css/book.css' />">
</head>
<body>
<h1>Danh Sách Sách</h1>
<br/>
<%-- Hiển thị findALl and phân trang--%>
<table border="1">
    <thead>
    <tr>
        <th>Id</th>
        <th>Title</th>
        <th>Author</th>
        <th>Price</th>
        <th>Action</th>
    </tr>
    </thead>

    <tbody>
    <c:forEach items="${books}" var="books" varStatus="loop">
        <tr>
            <td>${books.id}</td>
            <td>${books.title}</td>
            <td>${books.author}</td>
            <td>${books.price}</td>
            <td>
                <a href="">Sửa</a>
                <a href="">Xóa</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<%--Phân trang --%>
<div>
    <c:forEach var="i" begin="1" end="${totalPage}">
        <a href="${pageContext.request.contextPath}/bookController/findAll?pageNumber=${i}&pageSize=${pageSize}">${i}</a>
    </c:forEach>
</div>
</body>
</html>
