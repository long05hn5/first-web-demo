/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.RoleDAO;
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
import java.sql.Timestamp;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class CreateTaskServlet extends HttpServlet {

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
            out.println("<title>Servlet CreateTaskServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet CreateTaskServlet at " + request.getContextPath() + "</h1>");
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
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("acc");
        if (acc == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        RoleDAO rdao = new RoleDAO();
        boolean canCreateTask = rdao.canCreate(acc.getRole().getRoleName(), "Task");
        if (!canCreateTask) {
            response.sendRedirect("task");
            return;
        }

        TaskDAO dao = new TaskDAO();
        request.setAttribute("canCreateTask", canCreateTask);
        request.setAttribute("listStatus", dao.getAllStatus());
        request.setAttribute("listAccount", dao.getAllAccounts());
        request.getRequestDispatcher("createTask.jsp").forward(request, response);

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
        HttpSession session = request.getSession();
        Account acc = (Account) session.getAttribute("acc");
        if (acc == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        RoleDAO rdao = new RoleDAO();
        if (!rdao.canCreate(acc.getRole().getRoleName(), "Task")) {
            response.sendRedirect("task");
            return;
        }

        Timestamp date = new Timestamp(System.currentTimeMillis());
        String taskType = request.getParameter("taskType");
        if (taskType == null || taskType.trim().isEmpty()) {
            taskType = "Task";
        }
        String deadlineParam = request.getParameter("deadline");
        Timestamp deadline = null;
        if (deadlineParam != null && !deadlineParam.trim().isEmpty()) {
            deadline = Timestamp.valueOf(LocalDateTime.parse(deadlineParam));
        }
        String priority = request.getParameter("priority");
        String title = request.getParameter("title");
        String description = request.getParameter("description");

        String actionType = request.getParameter("actionType");
        String statusParam = request.getParameter("status");
        int status = 1;
        if (!"draft".equals(actionType) && statusParam != null && !statusParam.trim().isEmpty()) {
            status = Integer.parseInt(statusParam);
        }

        String assignParam = request.getParameter("assignId");
        int assignId = acc.getId();
        if (assignParam != null && !assignParam.trim().isEmpty()) {
            assignId = Integer.parseInt(assignParam.trim());
        }

        TaskDAO dao = new TaskDAO();
        Task task = new Task(taskType, Integer.parseInt(priority), title, description, 0, assignId, date, acc.getId(), status);
        task.setDeadline(deadline);
        boolean created = dao.createTask(task);

        response.sendRedirect("task");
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
