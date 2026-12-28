/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.AccountDAO;
import DAO.RoleDAO;
import Entity.Account;
import Entity.ResourceRole;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 *
 * @author Admin
 */
public class AccountManagerServlet extends HttpServlet {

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
        doGet(request, response);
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
            return;
        }
        RoleDAO rDao = new RoleDAO();
        String roleName = acc.getRole().getRoleName();
        if (!rDao.canRead(roleName, "Account")) {
            response.sendRedirect("task");
            return;
        }

        AccountDAO dao = new AccountDAO();
        String keyword = request.getParameter("keyword");

        int totalMember = dao.countAvgMember();
        int totalAdmin = dao.countAdmin();
        int totalUser = dao.countMember();
        int totalPending = dao.countPendingAccount();

        List<Account> list;
        if (keyword != null && !keyword.trim().isEmpty()) {
            list = dao.searchAccountManage(keyword.trim());
        } else {
            list = dao.getAlAccountManage();
        }

        List<ResourceRole> listR = rDao.getAllResourceRole();
        request.setAttribute("listR", listR);

        int activeThisWeek = dao.countActiveThisWeek();
        request.setAttribute("activeThisWeek", activeThisWeek);

        request.setAttribute("totalMember", totalMember);
        request.setAttribute("totalAdmin", totalAdmin);
        request.setAttribute("totalUser", totalUser);
        request.setAttribute("totalPending", totalPending);
        request.setAttribute("accountList", list);

        request.getRequestDispatcher("manageAccount.jsp").forward(request, response);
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
        RoleDAO rDao = new RoleDAO();
        String roleName = acc.getRole().getRoleName();
        if (!rDao.canRead(roleName, "Account")) {
            response.sendRedirect("task");
            return;
        }
        
        String idRe = request.getParameter("id");
        String var = request.getParameter("var");
        boolean value = request.getParameter("value") != null;
        if (idRe != null && !idRe.isEmpty() && var != null) {
            try {
                int id = Integer.parseInt(idRe);
                RoleDAO dao = new RoleDAO();
                dao.updateResourceRole(id, var, value);
            } catch (Exception e) {
                System.out.println("AccountManager" + e.getMessage());
            }
        }

        response.sendRedirect("accountmanager");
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
