package Controller;

import DAO.RoleDAO;

public class Main {

    public static void main(String[] args) {
     RoleDAO dao  = new RoleDAO();
        System.out.println(dao.updateResourceRole(2, "create", true));
  

    }
}
