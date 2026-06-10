package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.GeminiService;

import java.io.IOException;

@WebServlet("/placement")
public class PlacementServlet extends HttpServlet {
    private final GeminiService geminiService = new GeminiService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String category = request.getParameter("category");
            String prompt = "Generate 5 practice questions for " + category + " for a student preparing for placements. Return them as bullet points.";
            String result = geminiService.ask(prompt);
            request.setAttribute("placementResult", result);
            request.getRequestDispatcher("/jsp/placement.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Placement generation failed", e);
        }
    }
}
