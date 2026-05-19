package com.auth.servlet;

import com.auth.dao.UserDAO;
import com.auth.model.User;
import com.auth.util.EmailUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Random;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (userDAO.isEmailExists(email)) {
            request.setAttribute("errorMessage", "Email already registered!");
            request.getRequestDispatcher("register.jsp").forward(request, response);
            return;
        }

        // Generate 6-digit OTP
        String otp = String.format("%06d", new Random().nextInt(999999));

        User user = new User(name, email, password);
        user.setOtp(otp);

        if (userDAO.registerUser(user)) {
            // Send OTP via Email
            boolean emailSent = EmailUtil.sendOTP(email, otp);
            
            if (emailSent) {
                HttpSession session = request.getSession();
                session.setAttribute("registeredEmail", email);
                response.sendRedirect("verify.jsp");
            } else {
                request.setAttribute("errorMessage", "Failed to send OTP to email. Please try again.");
                request.getRequestDispatcher("register.jsp").forward(request, response);
            }
        } else {
            request.setAttribute("errorMessage", "Registration failed. Please try again.");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}
