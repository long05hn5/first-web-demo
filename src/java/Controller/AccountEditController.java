/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.AccountDAO;
import DAO.RoleDAO;
import DTO.AccountDTO;
import DTO.AccountException;
import DTO.UpdateAccount;
import Entity.Account;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

/**
 *
 * @author Admin
 */
public class AccountEditController extends HttpServlet {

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
            out.println("<title>Servlet ProductEditController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ProductEditController at " + request.getContextPath() + "</h1>");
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
        Account currentAcc = (Account) session.getAttribute("acc");
        if (currentAcc == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        RoleDAO rdao = new RoleDAO();
        String roleName = currentAcc.getRole().getRoleName();
        boolean canDeleteAccount = rdao.canDelete(roleName, "Account");
        boolean canUpdateAccount = rdao.canUpdate(roleName, "Account");
        boolean canReadAccount = rdao.canRead(roleName, "Account");

        if (!canReadAccount && !canUpdateAccount) {
            response.sendRedirect("account");
            return;
        }

        String id = request.getParameter("id");
        if (id == null || id.trim().isEmpty()) {
            response.sendRedirect("account");
            return;
        }

        AccountDAO dao = new AccountDAO();
        Account acc = dao.getAccountById(Integer.parseInt(id));
        if (acc == null) {
            response.sendRedirect("account");
            return;
        }

        request.setAttribute("canDeleteAccount", canDeleteAccount);
        request.setAttribute("canUpdateAccount", canUpdateAccount);
        request.setAttribute("canReadAccount", canReadAccount);
        request.setAttribute("acc", acc);
        request.getRequestDispatcher("edit.jsp").forward(request, response);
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
        Account currentAcc = (Account) session.getAttribute("acc");
        if (currentAcc == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        RoleDAO rdao = new RoleDAO();
        String roleName = currentAcc.getRole().getRoleName();
        if (!rdao.canUpdate(roleName, "Account")) {
            response.sendRedirect("account");
            return;
        }

        String id = request.getParameter("id");
        if (id == null || id.trim().isEmpty()) {
            response.sendRedirect("account");
            return;
        }
        AccountDAO dao = new AccountDAO();
        int accId = Integer.parseInt(id);
        Account oldAcc = dao.getAccountById(accId);
        if (oldAcc == null) {
            response.sendRedirect("account");
            return;
        }
        String name = request.getParameter("name");
        String age = request.getParameter("age");
        String address = request.getParameter("address");
        String email = request.getParameter("email");
        String phoneNumber = request.getParameter("phoneNumber");
        String password = request.getParameter("password");
        String mess = "";

        if (password == null || password.trim().isEmpty()) {
            password = oldAcc.getPassword();
        }

        AccountDTO dto = new AccountDTO(Integer.parseInt(id), oldAcc.getAccount(), name, age, address, email, phoneNumber, password);
        AccountException exp = new AccountException(dto);
        try {
            if (exp.isValid()) {
                UpdateAccount acc = new UpdateAccount(Integer.parseInt(id), name, Integer.parseInt(age), address, email, phoneNumber, password);
                dao.updateAccount(acc);
                mess = "Update Succesfull";
            }
        } catch (NumberFormatException e) {
            System.out.println("checkUpdate" + e.getMessage());
        }
        request.setAttribute("canUpdateAccount", true);
        request.setAttribute("canReadAccount", rdao.canRead(roleName, "Account"));
        request.setAttribute("canDeleteAccount", rdao.canDelete(roleName, "Account"));
        request.setAttribute("mess", mess);
        request.setAttribute("exp", exp);
        request.setAttribute("acc", dto);
        request.getRequestDispatcher("edit.jsp").forward(request, response);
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
