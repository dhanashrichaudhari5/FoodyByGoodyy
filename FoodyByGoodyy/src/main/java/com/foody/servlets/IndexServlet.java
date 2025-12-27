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

/**
 * Servlet implementation class IndexServlet
 */
@WebServlet("/index")
public class IndexServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Load categories or menu from database
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/foody_db", "root", "Ruchi@2004");
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM categories");
            ResultSet rs = stmt.executeQuery();
            // Pass to HTML (placeholder)
            response.getWriter().println("Menu loaded!");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}