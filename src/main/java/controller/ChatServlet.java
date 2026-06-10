package controller;

import dao.ChatHistoryDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.ChatHistory;
import model.Student;
import service.GeminiService;

import java.io.IOException;

@WebServlet("/chat")
public class ChatServlet extends HttpServlet {
    private final GeminiService geminiService = new GeminiService();
    private final ChatHistoryDao chatHistoryDao = new ChatHistoryDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("student") == null) {
            response.sendRedirect(request.getContextPath() + "/jsp/login.jsp");
            return;
        }

        try {
            Student student = (Student) session.getAttribute("student");
            String message = request.getParameter("message");
            String prompt = "You are a student assistant. Answer the student's query clearly and concisely. Query: " + message;
            String aiResponse = geminiService.ask(prompt);

            ChatHistory chat = new ChatHistory();
            chat.setStudentId(student.getId());
            chat.setMessage(message);
            chat.setResponse(aiResponse);
            chatHistoryDao.save(chat);

            request.setAttribute("response", aiResponse);
            request.setAttribute("history", chatHistoryDao.findByStudent(student.getId()));
            request.getRequestDispatcher("/jsp/chat.jsp").forward(request, response);
        } catch (Exception e) {
            request.setAttribute("error", "Chat failed: " + e.getMessage());
            request.getRequestDispatcher("/jsp/chat.jsp").forward(request, response);
        }
    }
}
