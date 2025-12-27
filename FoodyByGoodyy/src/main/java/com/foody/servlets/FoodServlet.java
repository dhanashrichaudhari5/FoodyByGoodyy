package com.foody.servlets;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/food")
public class FoodServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Load food from database and show on page (simple version)
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/foody_db", "root", "Ruchi@2004");
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM food_items");
            ResultSet rs = stmt.executeQuery();
            // In real app, pass data to HTML (use JSP for now)
            response.getWriter().println("Food loaded!");  // Placeholder
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Add to cart (store in session)
        String itemId = request.getParameter("itemId");
        // Add to cart list (use a list in session)
        response.sendRedirect("food.html");  // Stay on page
    }
}