package com.foody.servlets;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;

public class AdminServlet extends HttpServlet {

    private Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // VERY IMPORTANT
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/foody_db",
                    "root",
                    "your_password"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Connection conn = getConnection();
        if (conn == null) {
            System.out.println("DB connection failed");
            return;
        }

        List<Map<String, String>> users = new ArrayList<>();
        List<Map<String, String>> products = new ArrayList<>();
        List<Map<String, String>> categories = new ArrayList<>();

        try {
            // ---------------- FETCH USERS ----------------
            PreparedStatement ps1 = conn.prepareStatement("SELECT id, name, email FROM user");
            ResultSet rs1 = ps1.executeQuery();

            while (rs1.next()) {
                Map<String, String> m = new HashMap<>();
                m.put("id", rs1.getString("id"));
                m.put("name", rs1.getString("name"));
                m.put("email", rs1.getString("email"));
                users.add(m);
            }

            // ---------------- FETCH CATEGORIES ----------------
            PreparedStatement ps2 = conn.prepareStatement("SELECT id, name, description FROM categories");
            ResultSet rs2 = ps2.executeQuery();

            while (rs2.next()) {
                Map<String, String> m = new HashMap<>();
                m.put("id", rs2.getString("id"));
                m.put("name", rs2.getString("name"));
                m.put("description", rs2.getString("description"));
                categories.add(m);
            }

            // ---------------- FETCH PRODUCTS ----------------
            PreparedStatement ps3 = conn.prepareStatement("SELECT id, name, category_id, price FROM food_items");
            ResultSet rs3 = ps3.executeQuery();

            while (rs3.next()) {
                Map<String, String> m = new HashMap<>();
                m.put("id", rs3.getString("id"));
                m.put("name", rs3.getString("name"));
                m.put("category", rs3.getString("category_id"));
                m.put("price", rs3.getString("price"));
                products.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // SEND TO JSP
        req.setAttribute("users", users);
        req.setAttribute("products", products);
        req.setAttribute("categories", categories);

        req.getRequestDispatcher("admin.jsp").forward(req, resp);
    }
}
