/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import static DAO.DBContext.connection;
import Entity.Account;
import Entity.NamePriority;
import Entity.StatusTask;
import Entity.Task;
import java.util.ArrayList;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;

/**
 *
 * @author Admin
 */
public class TaskDAO extends DBContext {

    public List<Task> getAllTask(int userId) {
        List<Task> list = new ArrayList<>();
        String sql = """
                     SELECT
                                              t.ID, t.TaskType, t.Priority, t.Title, t.Description, 
                                              t.Progress, t.AssignByUser, t.CreateAt, t.CreatedBy, t.UpdatedBy, t.UpdateAt, t.DeleteAt, t.DeletedBy, t.Status,
                                              creator.Name AS CreatorName, 
                                              assignee.Name AS AssignName,
                                              updated.Name AS UpdateName,
                                              deleted.Name AS DeleteName,
                                              statusName.StatusName AS StatusName,
                                              priorityName.NamePriority AS PriorityName
                                          FROM Task AS t
                                          LEFT JOIN Account AS creator ON t.CreatedBy = creator.ID
                                          LEFT JOIN Account AS assignee ON t.AssignByUser = assignee.ID
                                          LEFT JOIN Account AS updated ON t.UpdatedBy = updated.ID
                                          LEFT JOIN Account AS deleted ON t.DeletedBy = deleted.ID
                                          JOIN StatusTask AS statusName ON t.Status = statusName.IdStatus
                                          JOIN TypePriority AS priorityName ON t.Priority = priorityName.ID
                                          WHERE t.isDeleted = 0 AND (creator.ID = ? OR assignee.ID = ?) and ParentTaskId is null
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, userId);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Task tasks = new Task(
                        rs.getInt("ID"), rs.getString("TaskType"), rs.getInt("Priority"),
                        rs.getString("Title"), rs.getString("Description"), rs.getFloat("Progress"),
                        rs.getInt("AssignByUser"), rs.getTimestamp("CreateAt"), rs.getInt("CreatedBy"),
                        rs.getInt("UpdatedBy"), rs.getTimestamp("UpdateAt"), rs.getInt("DeletedBy"),
                        rs.getTimestamp("DeleteAt"), rs.getInt("Status")
                );

                Account acc = new Account();
                acc.setId(rs.getInt("CreatedBy"));
                acc.setName(rs.getString("CreatorName"));
                tasks.setAccountCreatedBy(acc);

                Account accUpdate = new Account();
                accUpdate.setId(rs.getInt("UpdatedBy"));
                accUpdate.setName(rs.getString("UpdateName"));
                tasks.setAccountUpdateBy(accUpdate);

                Account accAssgin = new Account();
                accAssgin.setId(rs.getInt("AssignByUser"));
                accAssgin.setName(rs.getString("AssignName"));
                tasks.setAccountAssinByUser(accAssgin);

                Account accDelete = new Account();
                accDelete.setId(rs.getInt("DeletedBy"));
                accDelete.setName(rs.getString("DeleteName"));
                tasks.setAccountDeleteBy(accDelete);

                StatusTask statusName = new StatusTask();
                statusName.setIdStatus(rs.getInt("Status"));
                statusName.setName(rs.getString("StatusName"));
                tasks.setStatusName(statusName);

                NamePriority priorityName = new NamePriority();
                priorityName.setId(rs.getInt("Priority"));
                priorityName.setName(rs.getString("PriorityName"));
                tasks.setPriorityName(priorityName);

                list.add(tasks);
            }
        } catch (Exception e) {
            System.out.println("getAllTask(): " + e.getMessage());
        }
        return list;
    }

    public Task getTaskById(int id) {
        String sql = """
                     select 
                         t.ID, t.TaskType, t.Priority, t.Title, t.Description, 
                         t.Progress, t.AssignByUser, t.CreateAt, t.CreatedBy, t.UpdatedBy, t.UpdateAt, t.DeleteAt, t.DeletedBy, t.Status, t.deadline,
                         creator.Name as CreatorName, 
                         assignee.Name as AssignName,
                         updated.Name as UpdateName,
                         deleted.Name as DeleteName,
                         statusName.StatusName as StatusName,
                         priorityName.NamePriority as PriorityName
                     from Task as t
                     left join Account as creator on t.CreatedBy = creator.ID
                     left join Account as assignee on t.AssignByUser = assignee.ID
                     left join Account as updated on t.UpdatedBy = updated.ID
                     left join Account as deleted on t.DeletedBy = deleted.ID
                     join StatusTask as statusName on t.Status = statusName.IdStatus
                     join TypePriority as priorityName on t.Priority = priorityName.ID   
                     where t.ID = ? and t.isDeleted = 0
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, id);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                Task tasks = new Task(
                        rs.getInt("ID"), rs.getString("TaskType"), rs.getInt("Priority"),
                        rs.getString("Title"), rs.getString("Description"), rs.getFloat("Progress"),
                        rs.getInt("AssignByUser"), rs.getTimestamp("CreateAt"), rs.getInt("CreatedBy"),
                        rs.getInt("UpdatedBy"), rs.getTimestamp("UpdateAt"), rs.getInt("DeletedBy"),
                        rs.getTimestamp("DeleteAt"), rs.getInt("Status")
                );
                tasks.setDeadline(rs.getTimestamp("deadline"));

                Account acc = new Account();
                acc.setId(rs.getInt("CreatedBy"));
                acc.setName(rs.getString("CreatorName"));
                tasks.setAccountCreatedBy(acc);

                Account accUpdate = new Account();
                accUpdate.setId(rs.getInt("UpdatedBy"));
                accUpdate.setName(rs.getString("UpdateName"));
                tasks.setAccountUpdateBy(accUpdate);

                Account accAssgin = new Account();
                accAssgin.setId(rs.getInt("AssignByUser"));
                accAssgin.setName(rs.getString("AssignName"));
                tasks.setAccountAssinByUser(accAssgin);

                Account accDelete = new Account();
                accDelete.setId(rs.getInt("DeletedBy"));
                accDelete.setName(rs.getString("DeleteName"));
                tasks.setAccountDeleteBy(accDelete);

                StatusTask statusName = new StatusTask();
                statusName.setIdStatus(rs.getInt("Status"));
                statusName.setName(rs.getString("StatusName"));
                tasks.setStatusName(statusName);

                NamePriority priorityName = new NamePriority();
                priorityName.setId(rs.getInt("Priority"));
                priorityName.setName(rs.getString("PriorityName"));
                tasks.setPriorityName(priorityName);

                return tasks;
            }
        } catch (Exception e) {
            System.out.println("getTaskById(): " + e.getMessage());
        }
        return null;
    }

    public List<Task> searchTasks(String keyword, int userId) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllTask(userId);
        }

        List<Task> list = new ArrayList<>();
        String sql = """
                     SELECT 
                         t.ID, t.TaskType, t.Priority, t.Title, t.Description, 
                         t.Progress, t.AssignByUser, t.CreateAt, t.CreatedBy, t.UpdatedBy, t.UpdateAt, t.DeleteAt, t.DeletedBy, t.Status,
                         creator.Name AS CreatorName, 
                         assignee.Name AS AssignName,
                         updated.Name AS UpdateName,
                         deleted.Name AS DeleteName,
                         statusName.StatusName AS StatusName,
                         priorityName.NamePriority AS PriorityName
                     FROM Task AS t
                     LEFT JOIN Account AS creator ON t.CreatedBy = creator.ID
                     LEFT JOIN Account AS assignee ON t.AssignByUser = assignee.ID
                     LEFT JOIN Account AS updated ON t.UpdatedBy = updated.ID
                     LEFT JOIN Account AS deleted ON t.DeletedBy = deleted.ID
                     JOIN StatusTask AS statusName ON t.Status = statusName.IdStatus
                     JOIN TypePriority AS priorityName ON t.Priority = priorityName.ID
                     WHERE t.isDeleted = 0
                       AND (creator.ID = ? OR assignee.ID = ?)
                       AND (t.Title LIKE ? OR t.Description LIKE ? OR t.TaskType LIKE ? OR assignee.Name LIKE ? OR creator.Name LIKE ?)
                     ORDER BY t.CreateAt DESC
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, userId);

            String searchPattern = "%" + keyword.trim() + "%";
            st.setString(3, searchPattern);
            st.setString(4, searchPattern);
            st.setString(5, searchPattern);
            st.setString(6, searchPattern);
            st.setString(7, searchPattern);

            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Task task = new Task(
                        rs.getInt("ID"), rs.getString("TaskType"), rs.getInt("Priority"),
                        rs.getString("Title"), rs.getString("Description"), rs.getFloat("Progress"),
                        rs.getInt("AssignByUser"), rs.getTimestamp("CreateAt"), rs.getInt("CreatedBy"),
                        rs.getInt("UpdatedBy"), rs.getTimestamp("UpdateAt"), rs.getInt("DeletedBy"),
                        rs.getTimestamp("DeleteAt"), rs.getInt("Status")
                );

                Account acc = new Account();
                acc.setId(rs.getInt("CreatedBy"));
                acc.setName(rs.getString("CreatorName"));
                task.setAccountCreatedBy(acc);

                Account accUpdate = new Account();
                accUpdate.setId(rs.getInt("UpdatedBy"));
                accUpdate.setName(rs.getString("UpdateName"));
                task.setAccountUpdateBy(accUpdate);

                Account accAssign = new Account();
                accAssign.setId(rs.getInt("AssignByUser"));
                accAssign.setName(rs.getString("AssignName"));
                task.setAccountAssinByUser(accAssign);

                Account accDelete = new Account();
                accDelete.setId(rs.getInt("DeletedBy"));
                accDelete.setName(rs.getString("DeleteName"));
                task.setAccountDeleteBy(accDelete);

                StatusTask statusName = new StatusTask();
                statusName.setIdStatus(rs.getInt("Status"));
                statusName.setName(rs.getString("StatusName"));
                task.setStatusName(statusName);

                NamePriority priorityName = new NamePriority();
                priorityName.setId(rs.getInt("Priority"));
                priorityName.setName(rs.getString("PriorityName"));
                task.setPriorityName(priorityName);

                list.add(task);
            }
        } catch (Exception e) {
            System.out.println("searchTasks(): " + e.getMessage());
        }
        return list;
    }

    public boolean updateTask(Task tasks) {
        String sql = """
                     UPDATE Task 
                     SET Title = ?, Description = ?, Priority = ?, Status = ?, 
                         Progress = ?, deadline = ?, UpdatedBy = ?, UpdateAt = GETDATE(), AssignByUser = ?
                     WHERE ID = ? AND isDeleted = 0
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, tasks.getTitle());
            st.setString(2, tasks.getDescription());
            st.setInt(3, tasks.getPriority());
            st.setInt(4, tasks.getStatus());
            st.setFloat(5, tasks.getProgress());
            st.setTimestamp(6, tasks.getDeadline());
            st.setInt(7, tasks.getUpdateBy());
            st.setInt(8, tasks.getAssignByUser());
            st.setInt(9, tasks.getIdTask());
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("updateTask(): " + e.getMessage());
        }
        return false;
    }

    public boolean deleteTask(int id, int deleteAccountId) {
        String sql = "UPDATE Task SET isDeleted = 1, DeletedBy = ?, DeleteAt = GETDATE() WHERE ID = ? AND isDeleted = 0";
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, deleteAccountId);
            st.setInt(2, id);
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("deleteTask(): " + e.getMessage());
        }
        return false;
    }

    public double getFinishPercent(int userId) {
        String sql = """
                     SELECT
                         CAST(COUNT(CASE WHEN Progress = 100 THEN 1 END) AS DECIMAL(10,2)) 
                         / NULLIF(COUNT(*), 0) * 100 AS FinishPercent
                     FROM Task
                     WHERE isDeleted = 0 AND (CreatedBy = ? OR AssignByUser = ?)
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, userId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return Math.round(rs.getDouble("FinishPercent") * 100.0) / 100.0;
            }
        } catch (Exception e) {
            System.out.println("getFinishPercent(): " + e.getMessage());
        }
        return 0;
    }

    public int countTaskCompleThisWeek(int userId) {
        String sql = """
                     DECLARE @ngay DATE = CAST(GETDATE() AS DATE);
                     DECLARE @dautuan DATE = DATEADD(DAY, -((DATEPART(WEEKDAY, @ngay) + @@DATEFIRST - 2) % 7), @ngay);
                     DECLARE @cuoituan DATE = DATEADD(DAY, 7, @dautuan);

                     SELECT COUNT(DISTINCT CAST([Date] AS DATE)) 
                     FROM Task 
                     WHERE isDeleted = 0
                       AND Progress = 100 
                       AND [Date] >= @dautuan 
                       AND [Date] < @cuoituan
                       AND (CreatedBy = ? OR AssignByUser = ?);
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, userId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countTaskCompleThisWeek(): " + e.getMessage());
        }
        return 0;
    }

    public int countDateNearDealine(int userId) {
        String sql = """
                     SELECT COUNT(*)
                     FROM Task
                     WHERE isDeleted = 0
                       AND Progress < 100
                       AND Deadline BETWEEN GETDATE() AND DATEADD(HOUR, 24, GETDATE())
                       AND (CreatedBy = ? OR AssignByUser = ?)
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, userId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countDateNearDealine(): " + e.getMessage());
        }
        return 0;
    }

    public int countTaskCompleteBeforeDeadline(int userId) {
        String sql = """
                     SELECT COUNT(*) FROM Task 
                     WHERE isDeleted = 0 AND Progress = 100
                       AND [Date] < Deadline AND (CreatedBy = ? OR AssignByUser = ?)
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, userId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countTaskCompleteBeforeDeadline(): " + e.getMessage());
        }
        return 0;
    }

    public int countInProgressTasksByUser(int userId) {
        String sql = """
                     SELECT COUNT(*)
                     FROM Task
                     WHERE isDeleted = 0
                       AND Progress < 100
                       AND (CreatedBy = ? OR AssignByUser = ?)
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, userId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countInProgressTasksByUser(): " + e.getMessage());
        }
        return 0;
    }

    public int countTheseTaskWhichNeed(int userId) {
        String sql = """
                     SELECT COUNT(*) FROM Task 
                     WHERE isDeleted = 0 AND Progress < 100
                       AND Priority IN (1, 2)
                       AND (CreatedBy = ? OR AssignByUser = ?)
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, userId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countTheseTaskWhichNeed(): " + e.getMessage());
        }
        return 0;
    }

    public int countTotalTasks(int userId) {
        String sql = """
                     SELECT COUNT(*) FROM Task
                     WHERE isDeleted = 0 AND (CreatedBy = ? OR AssignByUser = ?)
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, userId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countTotalTasks(): " + e.getMessage());
        }
        return 0;
    }

    public int countCompletedTasks(int userId) {
        String sql = """
                     SELECT COUNT(*) FROM Task
                     WHERE isDeleted = 0 AND Progress = 100 AND (CreatedBy = ? OR AssignByUser = ?)
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, userId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countCompletedTasks(): " + e.getMessage());
        }
        return 0;
    }

    public int countMyAssignedTasks(int userId) {
        String sql = """
                     SELECT COUNT(*) FROM Task
                     WHERE isDeleted = 0 AND AssignByUser = ?
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countMyAssignedTasks(): " + e.getMessage());
        }
        return 0;
    }

    public double getAvgCompletionDays(int userId) {
        String sql = """
                     SELECT ISNULL(AVG(CAST(DATEDIFF(HOUR, CreateAt, [Date]) AS DECIMAL(10,2)) / 24.0), 0)
                     FROM Task
                     WHERE isDeleted = 0 AND Progress = 100 AND [Date] IS NOT NULL
                       AND (CreatedBy = ? OR AssignByUser = ?)
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, userId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (Exception e) {
            System.out.println("getAvgCompletionDays(): " + e.getMessage());
        }
        return 0;
    }

    public int countPendingReviewTasks(int userId) {
        String sql = """
                     SELECT COUNT(*) FROM Task
                     WHERE isDeleted = 0 AND Progress >= 80 AND Progress < 100
                       AND (CreatedBy = ? OR AssignByUser = ?)
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, userId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countPendingReviewTasks(): " + e.getMessage());
        }
        return 0;
    }

    public int countTodayDeadlineTasks(int userId) {
        String sql = """
                     SELECT COUNT(*) FROM Task
                     WHERE isDeleted = 0 AND Progress < 100
                       AND CAST(Deadline AS DATE) = CAST(GETDATE() AS DATE)
                       AND (CreatedBy = ? OR AssignByUser = ?)
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, userId);
            st.setInt(2, userId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (Exception e) {
            System.out.println("countTodayDeadlineTasks(): " + e.getMessage());
        }
        return 0;
    }

    public boolean createTask(Task tasks) {
        Timestamp date = new Timestamp(System.currentTimeMillis());
        String sql = """
                     insert into Task (TaskType, Priority, Title, Description, Progress, AssignByUser, CreateAt, CreatedBy, Status, isDeleted, deadline)
                     values (?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?)
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setString(1, tasks.getTaskType());
            st.setInt(2, tasks.getPriority());
            st.setString(3, tasks.getTitle());
            st.setString(4, tasks.getDescription());
            st.setFloat(5, tasks.getProgress());
            st.setInt(6, tasks.getAssignByUser());
            st.setTimestamp(7, date);
            st.setInt(8, tasks.getCreateBy());
            st.setInt(9, tasks.getStatus());
            st.setTimestamp(10, tasks.getDeadline());
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("createTask(): " + e.getMessage());
        }
        return false;
    }

    public List<Task> getSubtasksByParentId(int parentId) {
        List<Task> list = new ArrayList<>();
        String sql = """
                 select ID, Title, Status
                 from Task
                 where ParentTaskID = ? and isDeleted = 0
                 """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, parentId);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Task t = new Task();
                t.setIdTask(rs.getInt("ID"));
                t.setTitle(rs.getString("Title"));
                t.setStatus(rs.getInt("Status"));
                list.add(t);
            }
        } catch (Exception e) {
            System.out.println("getSubtasksByParentId(): " + e.getMessage());
        }
        return list;
    }

    public List<StatusTask> getAllStatus() {
        List<StatusTask> list = new ArrayList<>();
        String sql = """
                     select IdStatus, StatusName
                     from StatusTask
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                StatusTask s = new StatusTask();
                s.setIdStatus(rs.getInt("IdStatus"));
                s.setName(rs.getString("StatusName"));
                list.add(s);
            }
        } catch (Exception e) {
            System.out.println("getAllStatus(): " + e.getMessage());
        }
        return list;
    }

    public List<Account> getAllAccounts() {
        List<Account> list = new ArrayList<>();
        String sql = """
                     select ID, Name
                     from Account
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Account a = new Account();
                a.setId(rs.getInt("ID"));
                a.setName(rs.getString("Name"));
                list.add(a);
            }
        } catch (Exception e) {
            System.out.println("getAllAccounts(): " + e.getMessage());
        }
        return list;
    }

    public double caculateSubTask(int parentTaskId) {
        String sql = """
                     SELECT 
                         (CAST((SELECT COUNT(*) FROM Task WHERE ParentTaskID = ? AND Status = 3 AND isDeleted = 0) AS FLOAT) 
                          / NULLIF((SELECT COUNT(*) FROM Task WHERE ParentTaskID = ? AND isDeleted = 0), 0)) * 100 AS PhanTramHoanThanh
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, parentTaskId);
            st.setInt(2, parentTaskId);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getFloat("PhanTramHoanThanh");
            }
        } catch (Exception e) {
            System.out.println("caculateSubTask: " + e.getMessage());
        }
        return 0;
    }

    public boolean updateSubStatus(int parentTaskId, int id) {
        String sql = """
                    update Task set Status = 3 where ParentTaskID = ? and id = ?
                    """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, parentTaskId);
            st.setInt(2, id);
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("updateSubStatus" + e.getMessage());
        }
        return false;
    }

    public boolean updateSubStatusDefault(int parentTaskId, int id) {
        String sql = """
                    update Task set Status = 1 where ParentTaskID = ? and id = ? 
                    """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, parentTaskId);
            st.setInt(2, id);
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("updateSubStatusDefault" + e.getMessage());
        }
        return false;
    }

    public boolean updateStatusDone(int id) {
        String sql = """
                     update Task set Status = 3 where id = ? and Progress = 100
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, id);
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("updateStatus" + e.getMessage());
        }
        return false;
    }

    public boolean updateStatusInprogress(int id) {
        String sql = """
                     update Task set Status = 2 where id = ? and Progress > 0  and Progress < 100
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, id);
            return st.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("updateStatus" + e.getMessage());
        }
        return false;
    }

    public boolean isParentTask(int id) {
        String sql = """
                     select count(*) 
                     from Task 
                     where ParentTaskID = ? and isDeleted = 0
                     """;
        try {
            PreparedStatement st = connection.prepareStatement(sql);
            st.setInt(1, id);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (Exception e) {
            System.out.println("isParentTask " + e.getMessage());
        }
        return false;
    }

}
//GetAllTask tro thanh getByUserId
//UserID lay tu session truyen vao
//Suy ra get All task la 1 userId
