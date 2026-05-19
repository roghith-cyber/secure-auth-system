package com.auth.servlet;

import com.auth.dao.UserDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/verify")
public class VerifyServlet extends HttpServlet {
    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAO();
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("registeredEmail");
        String otp = request.getParameter("otp");

        if (email == null) {
            response.sendRedirect("register.jsp");
            return;
        }

        if (userDAO.verifyOTP(email, otp)) {
            session.removeAttribute("registeredEmail");
            request.setAttribute("successMessage", "Account verified successfully! You can now log in.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            request.setAttribute("errorMessage", "Invalid OTP. Please try again.");
            request.getRequestDispatcher("verify.jsp").forward(request, response);
        }
    }
}
