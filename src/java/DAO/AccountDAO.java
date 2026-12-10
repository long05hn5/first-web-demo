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

}
