<%@ page import="java.util.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard - Foody By Goody</title>

    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/bootstrap/5.3.0/css/bootstrap.min.css">
</head>

<body style="background:#f7f7f7;">

    <div class="container mt-5">

        <h2 class="text-center mb-4">Admin Panel</h2>

        <!-- ---------------- USERS SECTION ---------------- -->
        <div class="card mb-4">
            <div class="card-header bg-primary text-white">
                <h5 class="mb-0">Users</h5>
            </div>
            <div class="card-body">

                <table class="table table-bordered table-striped">
                    <thead class="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Email</th>
                        </tr>
                    </thead>

                    <tbody>
                    <%
                        List<Map<String,String>> user =
                                (List<Map<String,String>>) request.getAttribute("user");

                        if (user != null && !user.isEmpty()) {

                            for (Map<String,String> u : user) {
                    %>

                        <tr>
                            <td><%= u.get("id") %></td>
                            <td><%= u.get("name") %></td>
                            <td><%= u.get("email") %></td>
                        </tr>

                    <%
                            }
                        } else {
                    %>
                        <tr>
                            <td colspan="3" class="text-center text-danger">
                                No users found
                            </td>
                        </tr>

                    <% } %>
                    </tbody>
                </table>

            </div>
        </div>


        <!-- ---------------- CATEGORIES SECTION ---------------- -->
        <div class="card mb-4">
            <div class="card-header bg-success text-white">
                <h5 class="mb-0">Categories</h5>
            </div>
            <div class="card-body">

                <table class="table table-bordered table-striped">
                    <thead class="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Category Name</th>
                            <th>Description</th>
                        </tr>
                    </thead>

                    <tbody>
                    <%
                        List<Map<String,String>> categories =
                                (List<Map<String,String>>) request.getAttribute("categories");

                        if (categories != null && !categories.isEmpty()) {

                            for (Map<String,String> c : categories) {
                    %>

                        <tr>
                            <td><%= c.get("id") %></td>
                            <td><%= c.get("name") %></td>
                            <td><%= c.get("description") %></td>
                        </tr>

                    <%
                            }
                        } else {
                    %>
                        <tr>
                            <td colspan="3" class="text-center text-danger">
                                No categories found
                            </td>
                        </tr>

                    <% } %>
                    </tbody>
                </table>

            </div>
        </div>



        <!-- ---------------- PRODUCTS SECTION ---------------- -->
        <div class="card mb-5">
            <div class="card-header bg-warning">
                <h5 class="mb-0">Products</h5>
            </div>

            <div class="card-body">

                <table class="table table-bordered table-striped">
                    <thead class="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Food Item Name</th>
                            <th>Category ID</th>
                            <th>Price</th>
                        </tr>
                    </thead>

                    <tbody>
                    <%
                        List<Map<String,String>> products =
                                (List<Map<String,String>>) request.getAttribute("products");

                        if (products != null && !products.isEmpty()) {

                            for (Map<String,String> p : products) {
                    %>

                        <tr>
                            <td><%= p.get("id") %></td>
                            <td><%= p.get("name") %></td>
                            <td><%= p.get("category") %></td>
                            <td><%= p.get("price") %></td>
                        </tr>

                    <%
                            }
                        } else {
                    %>
                        <tr>
                            <td colspan="4" class="text-center text-danger">
                                No products found
                            </td>
                        </tr>

                    <% } %>
                    </tbody>
                </table>

            </div>
        </div>

    </div>

</body>
</html>
