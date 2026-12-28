/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
//DAO viet tat cua data access object(Thao tac lay du lieu tu database) va maping thanh entity
package DAO;

import static DAO.DBContext.connection;
import DTO.CreateAccountDTO;
import DTO.UpdateAccount;
import Entity.Account;
import Entity.Role;
import Entity.Task;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

/**
 *
 * @author Admin
 */
public class AccountDAO extends DBContext {

    public List<Account> getAllAccount() {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT a.*, r.RoleName FROM Account a JOIN Role r ON a.RoleID = r.ID WHERE a.Status = 1";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Account acc = new Account(rs.getInt("ID"), rs.getString("Account"), rs.getString("Name"), rs.getInt("Age"), rs.getString("Address"), rs.getString("Email"), rs.getString("PhoneNumber"));
                acc.setRoleId(rs.getInt("RoleID"));
                acc.setRole(new Role(rs.getInt("RoleID"), rs.getString("RoleName")));
                acc.setStatus(rs.getBoolean("Status"));
                list.add(acc);
            }
            return list;
        } catch (Exception ex) {
            System.out.println("getAllAccount()" + ex.getMessage());
        }
        return list;

    }

    public Account getAccountById(int id) {
        String sql = "select a.*, r.RoleName from Account a join Role r on a.RoleID = r.ID where a.id = ? and a.Status = 1";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, id);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                Account acc = new Account(rs.getInt("ID"), rs.getString("Account"), rs.getString("Name"), rs.getInt("Age"), rs.getString("Address"), rs.getString("Email"), rs.getString("PhoneNumber"));
                acc.setRoleId(rs.getInt("RoleID"));
                acc.setRole(new Role(rs.getInt("RoleID"), rs.getString("RoleName")));
                acc.setStatus(rs.getBoolean("Status"));
                acc.setPassword(rs.getString("Password"));
                return acc;
            }
        } catch (Exception e) {
            System.out.println("getAccountById" + e.getMessage());
            return null;
        }
        return null;
    }

    public Account loginClothingShop(String account, String password) {
        String sql = "select a.*, r.RoleName from Account a join Role r on a.RoleID = r.ID where a.account = ? and a.password = ? and a.Status = 1";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, account);
            st.setString(2, password);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Account acc = new Account(rs.getInt("ID"), rs.getString("Account"), rs.getString("Name"), rs.getInt("Age"), rs.getString("Address"), rs.getString("Email"), rs.getString("PhoneNumber"));
                acc.setRoleId(rs.getInt("RoleID"));
                acc.setRole(new Role(rs.getInt("RoleID"), rs.getString("RoleName")));
                acc.setStatus(rs.getBoolean("Status"));
                return acc;
            }
        } catch (Exception e) {
            System.out.println("loginClothingShop" + e.getMessage());
        }
        return null;
    }

    public List<Account> searchByName(String name) {
        List<Account> list = new ArrayList<>();
        String sql = "select a.*, r.RoleName from Account a join Role r on a.RoleID = r.ID where a.[Name] like ? and a.Status = 1";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, "%" + name + "%");
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Account acc = new Account(rs.getInt("ID"), rs.getString("Account"), rs.getString("Name"), rs.getInt("Age"), rs.getString("Address"), rs.getString("Email"), rs.getString("PhoneNumber"));
                acc.setRoleId(rs.getInt("RoleID"));
                acc.setRole(new Role(rs.getInt("RoleID"), rs.getString("RoleName")));
                acc.setStatus(rs.getBoolean("Status"));
                list.add(acc);
            }
        } catch (Exception e) {
            System.out.println("searchByName()" + e.getMessage());
        }
        return list;
    }

    public boolean insertAccount(CreateAccountDTO acc) {
        String sql = "insert into account (account,password,name,RoleID,Status) values(?,?,?,2,1)";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, acc.getAccount());
            st.setString(2, acc.getPassword());
            st.setString(3, acc.getName());
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("insertAccount()" + e.getMessage());
            return false;
        }
    }

    public boolean updateAccount(UpdateAccount acc) {
        String sql = "update Account set name = ?, age = ?, address = ?, Email = ?, PhoneNumber = ?, Password = ? where ID = ? and Status = 1";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, acc.getName());
            st.setInt(2, acc.getAge());
            st.setString(3, acc.getAddress());
            st.setString(4, acc.getEmail());
            st.setString(5, acc.getPhoneNumber());
            st.setString(6, acc.getPassword());
            st.setInt(7, acc.getId());
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("updateAccount" + e.getMessage());
            return false;
        }
    }

    public boolean deleteAccount(String id) {
        String sql = "update Account set Status = 0 where id = ?";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, id);
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("deleteAccount" + e.getMessage());
            return false;
        }
    }

    public int countAvgMember() {
        String sql = """
                     SELECT COUNT(*) AS 'Tổng số thành viên' FROM Account WHERE isDeleted = 0
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countMember()" + e.getMessage());
        }
        return 0;
    }

    public int countAdmin() {
        String sql = """
                     SELECT COUNT(*) AS 'Quản trị viên - Admin' FROM Account WHERE RoleId = 1 AND isDeleted = 0;
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countAdmin()" + e.getMessage());
        }
        return 0;
    }

    public boolean checkLastLoginMember(int id) {
        String sql = """
                     Update Acocunt set LastLogin = GETDATE() WHERE ID = ?
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, id);
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("checkLastLoginMember()" + e.getMessage());
        }
        return false;
    }

    public List<Account> getAlAccountManage() {
        List<Account> list = new ArrayList<>();
        String sql = """
                     select a.Name, r.RoleName, a.Status, count(t.AssignByUser) as 'Task đang phụ trách', a.LastLogin from Account a 
                     join Role r on a.RoleID = r.ID
                     left join Task t on a.ID = t.AssignByUser
                     group by a.Name, r.RoleName, a.Status, r.ID,t.AssignByUser, a.LastLogin
                     order by r.ID asc, count(t.AssignByUser) desc
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Account acc = new Account();
                acc.setName(rs.getString(1));
                acc.setRole(new Role(0, rs.getString("RoleName")));
                acc.setStatus(rs.getBoolean(3));
                acc.setTaskCount(rs.getInt(4));
                acc.setLastLogin(rs.getTimestamp(5));
                list.add(acc);
            }

        } catch (Exception e) {
            System.out.println("getAlAccountManage()" + e.getMessage());
        }
        return list;
    }

    public int countMember() {
        String sql = """
                     SELECT COUNT(*) AS 'Thành viên - Member' FROM Account WHERE RoleId = 2 AND isDeleted = 0;
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countMember()" + e.getMessage());
        }
        return 0;
    }

    public int countPendingAccount() {
        String sql = """
                     SELECT COUNT(*) FROM Account WHERE Status = 0 AND isDeleted = 0;
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countPendingAccount()" + e.getMessage());
        }
        return 0;
    }

    public void updateLastLogin(int accountId) {
        String sql = "UPDATE Account SET LastLogin = GETDATE() WHERE Id = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, accountId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Account> searchAccountManage(String keyword) {
        List<Account> list = new ArrayList<>();
        String sql = """
                     select a.ID, a.Name, a.Email, r.RoleName, a.Status, count(t.AssignByUser) as TaskCount, a.LastLogin
                     from Account a
                     join Role r on a.RoleID = r.ID
                     left join Task t on a.ID = t.AssignByUser
                     where a.Name like ? or a.Email like ?
                     group by a.ID, a.Name, a.Email, r.RoleName, a.Status, r.ID, t.AssignByUser, a.LastLogin
                     order by r.ID asc, count(t.AssignByUser) desc
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            String key = "%" + keyword + "%";
            st.setString(1, key);
            st.setString(2, key);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Account acc = new Account();
                acc.setId(rs.getInt("ID"));
                acc.setName(rs.getString("Name"));
                acc.setEmail(rs.getString("Email"));
                acc.setRole(new Role(0, rs.getString("RoleName")));
                acc.setStatus(rs.getBoolean("Status"));
                acc.setTaskCount(rs.getInt("TaskCount"));
                acc.setLastLogin(rs.getTimestamp("LastLogin"));
                list.add(acc);
            }
        } catch (Exception e) {
            System.out.println("searchAccountManage() " + e.getMessage());
        }
        return list;
    }

    public int countActiveThisWeek() {
        String sql = """
                     SELECT COUNT(*) FROM Account
                     WHERE isDeleted = 0
                     AND LastLogin >= DATEADD(DAY, -7, GETDATE())
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countActiveThisWeek() " + e.getMessage());
        }
        return 0;
    }

}
