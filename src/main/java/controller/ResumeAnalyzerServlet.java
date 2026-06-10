package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import service.GeminiService;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@WebServlet("/resume-analyzer")
@MultipartConfig
public class ResumeAnalyzerServlet extends HttpServlet {
    private final GeminiService geminiService = new GeminiService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            Part filePart = request.getPart("resume");
            String text = new String(filePart.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            String prompt = "Analyze this resume text and provide ATS Score, Missing Skills, Suggestions, Strengths, Weaknesses in a structured table. Resume text:\n" + text;
            String result = geminiService.ask(prompt);
            request.setAttribute("resumeReport", result);
            request.getRequestDispatcher("/jsp/resume.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Resume analysis failed", e);
        }
    }
}
