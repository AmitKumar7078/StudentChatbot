package controller;

import dao.AdminDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Admin;

import java.io.IOException;

@WebServlet("/admin-login")
public class AdminLoginServlet extends HttpServlet {
    private final AdminDao adminDao = new AdminDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            Admin admin = adminDao.login(email, password);
            if (admin != null) {
                HttpSession session = request.getSession(true);
                session.setAttribute("admin", admin);
                response.sendRedirect(request.getContextPath() + "/jsp/admin-dashboard.jsp");
            } else {
                request.setAttribute("error", "Invalid admin credentials.");
                request.getRequestDispatcher("/jsp/admin-login.jsp").forward(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "Admin login failed: " + e.getMessage());
            request.getRequestDispatcher("/jsp/admin-login.jsp").forward(request, response);
        }
    }
}
