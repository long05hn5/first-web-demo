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
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Timestamp;
import java.time.LocalDateTime;

/**
 *
 * @author Admin
 */
public class TaskEditController extends HttpServlet {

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
            out.println("<title>Servlet TaskEditController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet TaskEditController at " + request.getContextPath() + "</h1>");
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
        Account acc = (Account) request.getSession().getAttribute("acc");

        if (acc == null) {
            response.sendRedirect("login.jsp");
        } else {
            RoleDAO rdao = new RoleDAO();
            boolean canDeleteTask = rdao.canDelete(acc.getRole().getRoleName(), "Task");
            boolean canUpdateTask = rdao.canUpdate(acc.getRole().getRoleName(), "Task");
            boolean canReadTask = rdao.canRead(acc.getRole().getRoleName(), "Task");

            if (!canReadTask && !canUpdateTask) {
                response.sendRedirect("task");
                return;
            }

            String id = request.getParameter("id");
            if (id == null || id.trim().isEmpty()) {
                response.sendRedirect("task");
                return;
            }

            int taskId = Integer.parseInt(id);

            TaskDAO dao = new TaskDAO();
            Task task = dao.getTaskById(taskId);

            if (task == null) {
                response.sendRedirect("task");
                return;
            }
            request.setAttribute("canDeleteTask", canDeleteTask);
            request.setAttribute("canUpdateTask", canUpdateTask);
            request.setAttribute("canReadTask", canReadTask);
            request.setAttribute("task", task);
            request.setAttribute("subtasks", dao.getSubtasksByParentId(Integer.parseInt(id)));
            request.setAttribute("listStatus", dao.getAllStatus());
            request.setAttribute("listAccount", dao.getAllAccounts());
            request.getRequestDispatcher("createTask.jsp").forward(request, response);
        }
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
        Account acc = (Account) request.getSession().getAttribute("acc");
        if (acc == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        RoleDAO rdao = new RoleDAO();
        if (!rdao.canUpdate(acc.getRole().getRoleName(), "Task")) {
            response.sendRedirect("task");
            return;
        }

        int id = Integer.parseInt(request.getParameter("id"));
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        int priority = Integer.parseInt(request.getParameter("priority"));
        String actionType = request.getParameter("actionType");
        int assignId = Integer.parseInt(request.getParameter("assignId"));
        int status;
        if ("draft".equals(actionType)) {
            status = 1;
        } else {
            status = Integer.parseInt(request.getParameter("status"));
        }
        Timestamp deadline = Timestamp.valueOf(LocalDateTime.parse(request.getParameter("deadline")));

        String[] subTask = request.getParameterValues("subId");
        TaskDAO dao = new TaskDAO();
        if (subTask != null) {

            for (String sub : subTask) {
                int subId = Integer.parseInt(sub);
                String subStatus = request.getParameter(sub);
                if ("checked".equals(subStatus) || "3".equals(subStatus)) {
                    dao.updateSubStatus(id, subId);
                } else {
                    dao.updateSubStatusDefault(id, subId);
                }
            }
        }
        float progress = (float) dao.caculateSubTask(id);
        Task task = new Task(id, priority, title, description, progress, assignId, acc.getId(), status, deadline);
        dao.updateTask(task);
        if (dao.isParentTask(id)) {
            dao.updateStatusDone(id);
            dao.updateStatusInprogress(id);
        }
//  kiem tra bang cach lay du lieu tu dba so sanh tu para trong form, neu khac thi goi dao, khong thi return deafault
        //Kiem tra task dang thuc hien co phai la task cha hay khong.
        //Kiem tra % hoan thanh cua task con neu = 100 thi update status = 3 goi dao neu khac thi set = 2
        //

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
