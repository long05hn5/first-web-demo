/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.TaskDAO;
import Entity.Account;
import Entity.Task;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class TaskServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet TaskServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet TaskServlet at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String key = request.getParameter("key");
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("acc");
        TaskDAO dao = new TaskDAO();
        if (acc == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        List<Task> task = dao.searchTasks(key, acc.getId());
        double finishPercent = dao.getFinishPercent(acc.getId());
        int taskCompleThisWeek = dao.countTaskCompleThisWeek(acc.getId());
        int dateNearDealine = dao.countDateNearDealine(acc.getId());
        int inProgressTasks = dao.countInProgressTasksByUser(acc.getId());
        int completeTask = dao.countTaskCompleteBeforeDeadline(acc.getId());
        int needTask = dao.countTheseTaskWhichNeed(acc.getId());

        int totalTasks = dao.countTotalTasks(acc.getId());
        int completedTasks = dao.countCompletedTasks(acc.getId());
        int myTasksCount = dao.countMyAssignedTasks(acc.getId());
        int highPriorityCount = dao.countTheseTaskWhichNeed(acc.getId());
        int pendingReviewCount = dao.countPendingReviewTasks(acc.getId());
        double avgDays = dao.getAvgCompletionDays(acc.getId());
        int todayTasksCount = dao.countTodayDeadlineTasks(acc.getId());

       

        request.setAttribute("task", task);
        request.setAttribute("key", key);
        request.setAttribute("finishPercent", finishPercent);
        request.setAttribute("taskCompleThisWeek", taskCompleThisWeek);
        request.setAttribute("dateNearDealine", dateNearDealine);
        request.setAttribute("inProgressTasks", inProgressTasks);
        request.setAttribute("completeTask", completeTask);
        request.setAttribute("needTask", needTask);
        request.setAttribute("totalTasks", totalTasks);
        request.setAttribute("completedTasks", completedTasks);
        request.setAttribute("myTasksCount", myTasksCount);
        request.setAttribute("highPriorityCount", highPriorityCount);
        request.setAttribute("pendingReviewCount", pendingReviewCount);
        request.setAttribute("avgDays", avgDays);
        request.setAttribute("todayTasksCount", todayTasksCount);
        request.getRequestDispatcher("task.jsp").forward(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
