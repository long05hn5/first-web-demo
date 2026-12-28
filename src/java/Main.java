
import DAO.AccountDAO;
import DAO.RoleDAO;
import DAO.TaskDAO;
import Entity.Account;
import Entity.Task;
import java.security.Timestamp;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Main {

    public static void main(String[] args) {
        RoleDAO dao = new RoleDAO();
        TaskDAO daoa = new TaskDAO();
        System.out.println(daoa.deleteTask(10, 0));
    }

}
