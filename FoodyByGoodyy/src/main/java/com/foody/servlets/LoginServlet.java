package com.foody.servlets;

import java.io.IOException;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("login-email");
        String password = request.getParameter("login-password");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/foody_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                    "root",
                    "Ruchi@2004"
            );

            PreparedStatement stmt = conn.prepareStatement(
                    "SELECT * FROM user WHERE email = ? AND password = ?"
            );
            stmt.setString(1, email);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                String username = rs.getString("name");

                // Save in session
                HttpSession session = request.getSession();
                session.setAttribute("username", username);

                // If ADMIN login
                if (email.equals("dhanashri@2gmail.com")) {
                    response.sendRedirect("admin.jsp"); // use servlet
                } else {
                    response.sendRedirect("loginsuccess.jsp?username=" + username);
                }
            } else {
                // Wrong credentials
                response.sendRedirect("login.html?error=1");
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("login.html?error=db");
        }
    }
}
