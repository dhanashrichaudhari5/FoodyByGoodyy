package com.foody.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get cart from session, save order to database
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/foody_db", "Ruchi@2004");
            // Insert into orders table (example)
            PreparedStatement stmt = conn.prepareStatement("INSERT INTO orders (user_id, total_price, status) VALUES (1, 500, 'Pending')");
            stmt.executeUpdate();
            response.sendRedirect("index.html?success=1");  // Success
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}