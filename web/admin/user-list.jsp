<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>User Management</title>
    <style>
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 10px; border: 1px solid #ccc; }
        th { background-color: #eee; }
    </style>
</head>
<body>

<h2>User List</h2>
<a href="users?action=new">Add New User</a>

<table>
    <thead>
        <tr>
            <th>ID</th><th>User Code</th><th>Username</th><th>Email</th><th>Phone</th><th>Role</th><th>Rank</th><th>Status</th><th>Actions</th>
        </tr>
    </thead>
    <tbody>
    <c:forEach var="user" items="${userList}">
        <tr>
            <td>${user.userID}</td>
            <td>${user.userCode}</td>
            <td>${user.username}</td>
            <td>${user.email}</td>
            <td>${user.phone}</td>
            <td>${user.roleID.roleName}</td>
            <td>${user.rankID.rankName}</td>
            <td><c:choose>
                    <c:when test="${user.status}">Active</c:when>
                    <c:otherwise>Inactive</c:otherwise>
                </c:choose></td>
            <td>
                <a href="users?action=edit&id=${user.userID}">Edit</a> |
                <a href="users?action=delete&id=${user.userID}" onclick="return confirm('Are you sure?')">Delete</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>
