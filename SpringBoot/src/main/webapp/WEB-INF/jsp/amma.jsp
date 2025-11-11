<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Data Dashboard</title>
    <link rel="stylesheet" type="text/css" href="/css/style.css">
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f7fa;
            display: flex;
            justify-content: center;
            align-items: flex-start;
            height: 100vh;
            padding-top: 50px;
            margin: 0;
        }
        .register-container {
            background: #fff;
            padding: 30px 40px;
            border-radius: 10px;
            box-shadow: 0px 4px 10px rgba(0,0,0,0.1);
            width: 600px;
        }
        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 10px;
        }
        /* --- Top button section --- */
        .top-buttons {
            display: flex;
            justify-content: space-between;
            margin-bottom: 20px;
        }
        .top-buttons a {
            padding: 8px 16px;
            border: none;
            border-radius: 6px;
            text-decoration: none;
            font-weight: bold;
            color: white;
            transition: background 0.3s;
        }
        .btn-signout {
            background-color: #dc3545;
        }
        .btn-signout:hover {
            background-color: #b02a37;
        }
        .btn-add {
            background-color: #28a745;
        }
        .btn-add:hover {
            background-color: #1e7e34;
        }

        /* --- Table Styling --- */
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
        }
        th, td {
            border: 1px solid #ddd;
            padding: 10px;
            text-align: center;
        }
        th {
            background-color: #f2f2f2;
        }

        /* --- Action Buttons --- */
        a.btn-view, a.btn-update, a.btn-delete {
            padding: 5px 10px;
            border-radius: 5px;
            text-decoration: none;
            color: white;
        }
        .btn-view { background-color: #007bff; }
        .btn-update { background-color: #ffc107; color: black; }
        .btn-delete { background-color: #dc3545; }
        .btn-view:hover { background-color: #0056b3; }
        .btn-update:hover { background-color: #e0a800; }
        .btn-delete:hover { background-color: #c82333; }

        .error {
            color: red;
            text-align: center;
        }
        .message {
            color: green;
            text-align: center;
        }
    </style>
</head>
<body>

<div class="register-container">
    <h2>Welcome, ${userdata.username}</h2>

    <!-- Top Buttons -->
    <div class="top-buttons">
        <a href="./signout" class="btn-signout">Sign Out</a>
        <a href="./addentry" class="btn-add">+ Add Entry</a>
    </div>

    <c:if test="${not empty error}">
        <p class="error">${error}</p>
    </c:if>

    <c:if test="${not empty message}">
        <p class="message">${message}</p>
    </c:if>

    <h3 style="text-align:center;">Data Table</h3>
    <table>
        <tr>
            <th>ID</th>
            <th>Date</th>
            <th>Actions</th>
        </tr>

        <c:forEach var="entry" items="${data}">
            <tr>
                <td>${entry.id}</td>
                <td>${entry.date}</td>
                <td>
                    <a href="./view?id=${entry.id}" class="btn-view">View</a>
                    <a href="./update?id=${entry.id}" class="btn-update">Update</a>
                    <a href="./delete?id=${entry.id}" class="btn-delete"
                       onclick="return confirm('Are you sure you want to delete this record?');">Delete</a>
                </td>
            </tr>
        </c:forEach>

        <c:if test="${empty data}">
            <tr>
                <td colspan="3">No records found</td>
            </tr>
        </c:if>
    </table>
</div>

</body>
</html>
