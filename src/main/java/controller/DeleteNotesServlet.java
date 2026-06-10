package controller;

import dao.NoteDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/delete-notes")
public class DeleteNotesServlet extends HttpServlet {
    private final NoteDao noteDao = new NoteDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            noteDao.delete(id);
            response.sendRedirect(request.getContextPath() + "/notes");
        } catch (Exception e) {
            throw new ServletException("Unable to delete note", e);
        }
    }
}
