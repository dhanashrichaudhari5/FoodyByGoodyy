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

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {

        String name = request.getParameter("signup-name");
        String email = request.getParameter("signup-email");
        String password = request.getParameter("signup-password");
        
        try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/foody_db", "root", "Ruchi@2004");

            // Check duplicate email
            PreparedStatement check = conn.prepareStatement(
                "SELECT email FROM user WHERE email = ?");
            check.setString(1, email);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                response.sendRedirect("login.html?error=exists");
                return;
            }

            // Insert user
            PreparedStatement stmt = conn.prepareStatement(
                "INSERT INTO user (name, email, password) VALUES (?, ?, ?)");
            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.setString(3, password);

            int rows = stmt.executeUpdate();
            conn.close();

            if (rows > 0) {
                response.sendRedirect("login.html?success=1");
            } else {
                response.sendRedirect("login.html?error=insert");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("login.html?error=signup");
        }
    }
}
