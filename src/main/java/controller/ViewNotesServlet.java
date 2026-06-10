package controller;

import dao.NoteDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/notes")
public class ViewNotesServlet extends HttpServlet {
    private final NoteDao noteDao = new NoteDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String keyword = request.getParameter("keyword") == null ? "" : request.getParameter("keyword");
            request.setAttribute("notes", noteDao.findAll(keyword));
            request.getRequestDispatcher("/jsp/notes.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Failed to load notes", e);
        }
    }
}
