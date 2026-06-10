package controller;

import dao.NoteDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import model.Note;

import java.io.File;
import java.io.IOException;

@WebServlet("/upload-notes")
@MultipartConfig(fileSizeThreshold = 1024 * 1024, maxFileSize = 5 * 1024 * 1024)
public class UploadNotesServlet extends HttpServlet {
    private final NoteDao noteDao = new NoteDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String subject = request.getParameter("subject");
            String title = request.getParameter("title");
            String description = request.getParameter("description");
            Part filePart = request.getPart("file");

            String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdirs();

            String fileName = System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();
            String filePath = uploadPath + File.separator + fileName;
            filePart.write(filePath);

            Note note = new Note();
            note.setSubject(subject);
            note.setTitle(title);
            note.setDescription(description);
            note.setFilePath("uploads/" + fileName);

            if (noteDao.save(note)) {
                response.sendRedirect(request.getContextPath() + "/jsp/notes.jsp?status=uploaded");
            } else {
                response.sendRedirect(request.getContextPath() + "/jsp/notes.jsp?status=failed");
            }
        } catch (Exception e) {
            response.sendRedirect(request.getContextPath() + "/jsp/notes.jsp?status=error&msg=" + e.getMessage());
        }
    }
}
