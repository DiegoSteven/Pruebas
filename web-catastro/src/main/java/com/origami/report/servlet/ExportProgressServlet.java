package com.origami.report.servlet;

import com.origami.report.model.ExportProgress;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "export-progress", urlPatterns = {"/export-progress"})
public class ExportProgressServlet extends HttpServlet {

    @Inject
    private ExportProgress progressTracker;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json");
        try (PrintWriter out = response.getWriter()) {
            out.println("{" +
                    "\"percentage\":" + progressTracker.getPercentage() + "," +
                    "\"status\":\"" + progressTracker.getStatus() + "\"," +
                    "\"inProgress\":" + progressTracker.isInProgress() +
                    "}");
        }
    }

}
