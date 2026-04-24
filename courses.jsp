<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Available Courses</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #fafafa;
            padding: 30px;
        }

        table {
            width: 80%;
            border-collapse: collapse;
            background-color: white;
        }

        th, td {
            padding: 10px;
            border: 1px solid #ccc;
        }

        th {
            background-color: #e9eef5;
        }

        button {
            padding: 6px 12px;
            background-color: #198754;
            color: white;
            border: none;
        }

        .top-area {
            margin-bottom: 20px;
        }
    </style>
</head>

<body>

<div class="top-area">
    <h2>Available Courses</h2>
    <p>Welcome, ${studentName}</p>
    <a href="logout">Logout</a>
</div>

<table>
    <tr>
        <th>Course ID</th>
        <th>Course Name</th>
        <th>Instructor</th>
        <th>Credits</th>
        <th>Register</th>
    </tr>

    <c:forEach var="course" items="${courseList}">
        <tr>
            <td>${course.courseId}</td>
            <td>${course.courseName}</td>
            <td>${course.instructor}</td>
            <td>${course.credits}</td>
            <td>
                <form action="register/${course.courseId}" method="post">
                    <button type="submit">Register</button>
                </form>
            </td>
        </tr>
    </c:forEach>

</table>

</body>
</html>