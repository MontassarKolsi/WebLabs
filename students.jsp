<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"
    uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Students</title>
</head>
<body>
    <h1>Student List</h1>

    <!-- 1. Expression Language -->
    <h2>1. Expression Language (EL)</h2>

    <p>Name from URL: ${param.name}</p>


    <!-- 2. Conditional test -->
    <h2>2. Conditional Display</h2>

    <c:if test="${empty param.name}">
        <p>No name was provided!</p>
    </c:if>

    <c:if test="${not empty param.name}">
        <p>Welcome, <c:out value="${param.name}" />!</p>
    </c:if>


    <!-- 3. Loop -->
    <h2>3. Numbers from 1 to 5</h2>

    <ul>
        <c:forEach var="i" begin="1" end="5">
            <li>${i}</li>
        </c:forEach>
    </ul>


    <!-- 4. Variable -->
    <h2>4. JSTL Variable</h2>

    <c:set var="message" value="Welcome to StudentWeb!" />

    <p>${message}</p>

    <!-- 5. Dynamic MVC -->
    <h1>Students From DataBase</h1>

    <c:if test="${empty students}">
        <p>No students found.</p>
    </c:if>

    <c:if test="${not empty students}">

        <table border="1" cellpadding="10">

            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Section</th>
                <th>Grade</th>
            </tr>

            <c:forEach var="student" items="${students}">

                <tr>
                    <td><c:out value="${student.id}"/></td>
                    <td><c:out value="${student.name}"/></td>
                    <td><c:out value="${student.section}"/></td>
                    <td><c:out value="${student.grade}"/></td>
                </tr>

            </c:forEach>

        </table>

    </c:if>
</body>
</html>