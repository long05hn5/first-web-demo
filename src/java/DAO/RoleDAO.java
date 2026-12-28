package DAO;

import Entity.ResourceRole;
import Entity.Role;
import jakarta.servlet.jsp.jstl.sql.Result;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class RoleDAO extends DBContext {

    public List<Role> getAllRole() {
        List<Role> list = new ArrayList<>();
        String sql = "select * from role";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Role role = new Role(rs.getInt("id"), rs.getString("roleName"));
                list.add(role);
            }
        } catch (Exception e) {
            System.out.println("getAllRole" + e.getMessage());
        }
        return list;
    }

    public List<ResourceRole> getAllResourceRole() {
        List<ResourceRole> list = new ArrayList<>();
        String sql = """
                     select  rr.ID, r.RoleName, re.ResourceName, rr.CanCreate, rr.CanDelete, rr.CanRead, rr.CanUpdate 
                     from ResourceRole rr 
                     join Role r on rr.RoleID = r.ID 
                     join Resource re on rr.ResourceID = re.ResourceID
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                ResourceRole rr = new ResourceRole(rs.getInt("ID"), rs.getString("ResourceName"), rs.getString("RoleName"), rs.getBoolean("CanCreate"), rs.getBoolean("CanUpdate"), rs.getBoolean("CanDelete"), rs.getBoolean("CanRead"));
                list.add(rr);
            }
        } catch (Exception e) {
            System.out.println("getAllResourceRole()" + e.getMessage());
        }
        return list;
    }

    public boolean updateResourceRole(int id, String var, boolean value) {
        String check;
        switch (var) {
            case "create" ->
                check = "canCreate";
            case "update" ->
                check = "CanUpdate";
            case "delete" ->
                check = "CanDelete";
            case "read" ->
                check = "CanRead";
            default -> {
                return false;
            }
        }
        String sql = "UPDATE ResourceRole SET " + check + "= ? WHERE ID = ?";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setBoolean(1, value);
            st.setInt(2, id);
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("updateResourceRole()" + e.getMessage());
        }
        return false;
    }

    public boolean canDelete(String roleName, String resourceName) {
        String sql = """
                     select rr.CanDelete from ResourceRole  rr join Resource re on rr.ResourceID = re.ResourceID
                     join Role r on r.ID = rr.RoleID where r.RoleName = ? and re.ResourceName = ?
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, roleName);
            st.setString(2, resourceName);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getBoolean("CanDelete");
            }
        } catch (Exception e) {
            System.out.println("canDelete" + e.getMessage());
        }
        return false;
    }

    public boolean canRead(String roleName, String resourceName) {
        String sql = """
                    select rr.CanRead from ResourceRole  rr join Resource re on rr.ResourceID = re.ResourceID
                                         join Role r on r.ID = rr.RoleID where r.RoleName = ? and re.ResourceName = ?
                    """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, roleName);
            st.setString(2, resourceName);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getBoolean("CanRead");
            }
        } catch (Exception e) {
            System.out.println("canRead()" + e.getMessage());
        }
        return false;
    }

    public boolean canUpdate(String roleName, String resourceName) {
        String sql = """
                    select rr.CanUpdate from ResourceRole  rr join Resource re on rr.ResourceID = re.ResourceID
                                         join Role r on r.ID = rr.RoleID where r.RoleName = ? and re.ResourceName = ?
                    """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, roleName);
            st.setString(2, resourceName);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getBoolean("CanUpdate");
            }
        } catch (Exception e) {
            System.out.println("canUpdate()" + e.getMessage());
        }
        return false;
    }
    
    public boolean canCreate(String roleName, String resourceName) {
        String sql = """
                    select rr.CanCreate from ResourceRole  rr join Resource re on rr.ResourceID = re.ResourceID
                                         join Role r on r.ID = rr.RoleID where r.RoleName = ? and re.ResourceName = ?
                    """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, roleName);
            st.setString(2, resourceName);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getBoolean("CanCreate");
            }
        } catch (Exception e) {
            System.out.println("canCreate()" + e.getMessage());
        }
        return false;
    }
    
    

}
