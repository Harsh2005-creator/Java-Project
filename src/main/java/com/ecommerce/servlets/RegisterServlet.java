package com.ecommerce.servlets;

import com.ecommerce.beans.UserBean;
import com.ecommerce.dao.UserDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.logging.Logger;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final Logger logger = Logger.getLogger(RegisterServlet.class.getName());
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name").trim();
        String email = request.getParameter("email").trim();
        String password = request.getParameter("password").trim();
        String confirmPassword = request.getParameter("confirmPassword").trim();

        // Validation
        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            response.sendRedirect("register?error=All+fields+are+required");
            return;
        }

        if (!password.equals(confirmPassword)) {
            response.sendRedirect("register?error=Passwords+do+not+match");
            return;
        }

        if (password.length() < 6) {
            response.sendRedirect("register?error=Password+must+be+at+least+6+characters");
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            response.sendRedirect("register?error=Please+enter+a+valid+email");
            return;
        }

        if (userDAO.emailExists(email)) {
            response.sendRedirect("register?error=Email+already+registered.+Please+login.");
            return;
        }

        // Save user
        UserBean newUser = new UserBean(name, email, password);
        boolean success = userDAO.registerUser(newUser);

        if (success) {
            logger.info("New user registered: " + email);
            response.sendRedirect("login?success=Registration+successful!+Please+login.");
        } else {
            response.sendRedirect("register?error=Registration+failed.+Please+try+again.");
        }
    }
}