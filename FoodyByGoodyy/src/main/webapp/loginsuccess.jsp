<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login Success</title>
</head>
<body>

<script>
    // Get username passed from servlet
    const username = "<%= request.getParameter("username") %>";

    if (username && username.trim() !== "") {
        // Store in sessionStorage for frontend use
        sessionStorage.setItem("username", username);
    }

    // Redirect user to food page
    window.location.href = "food.html";
</script>

</body>
</html>
