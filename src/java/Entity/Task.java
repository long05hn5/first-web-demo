/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Entity;

import java.sql.Timestamp;

/**
 *
 * @author Admin
 */
public class Task {

    private int idTask;
    private String taskType;
    private int priority;
    private String title;
    private String description;
    private float progress;
    private int assignByUser;
    private Timestamp createAt;
    private int createBy;
    private int updateBy;
    private Timestamp updateAt;
    private int deleteBy;
    private Timestamp deleteAt;
    private int status;
    private Account accountCreatedBy;
    private Account accountAssinByUser;
    private Account accountDeleteBy;
    private Account accountUpdateBy;
    private StatusTask statusName;
    private NamePriority priorityName;
    private int parentTaskID;
    private int hierarchyLevel;
    private Timestamp deadline;
    private boolean isDeleted;

    public boolean isIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(boolean isDeleted) {
        this.isDeleted = isDeleted;
    }
    
    

    public Timestamp getDeadline() {
        return deadline;
    }

    public void setDeadline(Timestamp deadline) {
        this.deadline = deadline;
    }

    public int getParentTaskID() {
        return parentTaskID;
    }

    public void setParentTaskID(int parentTaskID) {
        this.parentTaskID = parentTaskID;
    }

    public int getHierarchyLevel() {
        return hierarchyLevel;
    }

    public void setHierarchyLevel(int hierarchyLevel) {
        this.hierarchyLevel = hierarchyLevel;
    }

    public NamePriority getPriorityName() {
        return priorityName;
    }

    public void setPriorityName(NamePriority priorityName) {
        this.priorityName = priorityName;
    }

    public Account getAccountUpdateBy() {
        return accountUpdateBy;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public StatusTask getStatusName() {
        return statusName;
    }

    public void setStatusName(StatusTask statusName) {
        this.statusName = statusName;
    }

    public void setAccountUpdateBy(Account accountUpdateBy) {
        this.accountUpdateBy = accountUpdateBy;
    }

    public Task() {
    }

    public Task(int idTask, int priority, String title, String description, float progress, int assignByUser, int updateBy, int status, Timestamp deadline) {
        this.idTask = idTask;
        this.priority = priority;
        this.title = title;
        this.description = description;
        this.progress = progress;
        this.assignByUser = assignByUser;
        this.updateBy = updateBy;
        this.status = status;
        this.deadline = deadline;
    }

   
    

    public Task(int idTask, String title, String description, int priority, int status, float progress, Timestamp deadline, int updateBy) {
        this.idTask = idTask;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.progress = progress;
        this.deadline = deadline;
        this.updateBy = updateBy;
    }

    public Task(String taskType, int priority, String title, String description, float progress, int assignByUser, Timestamp createAt, int createBy, int status) {
        this.taskType = taskType;
        this.priority = priority;
        this.title = title;
        this.description = description;
        this.progress = progress;
        this.assignByUser = assignByUser;
        this.createAt = createAt;
        this.createBy = createBy;
        this.status = status;
    }

    public Task(int idTask, float progress, int updateBy, Timestamp updateAt) {
        this.idTask = idTask;
        this.progress = progress;
        this.updateBy = updateBy;
        this.updateAt = updateAt;
    }

    public Task(int idTask, String taskType, int priority, String title, String description, float progress, int assignByUser, Timestamp createAt, int createBy, int updateBy, Timestamp updateAt, int deleteBy, Timestamp deleteAt, int status) {
        this.idTask = idTask;
        this.taskType = taskType;
        this.priority = priority;
        this.title = title;
        this.description = description;
        this.progress = progress;
        this.assignByUser = assignByUser;
        this.createAt = createAt;
        this.createBy = createBy;
        this.updateBy = updateBy;
        this.updateAt = updateAt;
        this.deleteBy = deleteBy;
        this.deleteAt = deleteAt;
        this.status = status;
    }

    public Task(int idTask, String taskType, int priority, String title, String description, float progress, int assignByUser, Timestamp createAt, int createBy, int updateBy, Timestamp updateAt, int deleteBy, Timestamp deleteAt) {
        this.idTask = idTask;
        this.taskType = taskType;
        this.priority = priority;
        this.title = title;
        this.description = description;
        this.progress = progress;
        this.assignByUser = assignByUser;
        this.createAt = createAt;
        this.createBy = createBy;
        this.updateBy = updateBy;
        this.updateAt = updateAt;
        this.deleteBy = deleteBy;
        this.deleteAt = deleteAt;
    }

    public Task(int idTask, String taskType, int priority, String title, String description, float progress, int assignByUser, Timestamp createAt, int createBy, int updateBy, Timestamp updateAt, int deleteBy, Timestamp deleteAt, Account accountCreatedBy, Account accountAssinByUser, Account accountDeleteBy, Account accountUpdateBy) {
        this.idTask = idTask;
        this.taskType = taskType;
        this.priority = priority;
        this.title = title;
        this.description = description;
        this.progress = progress;
        this.assignByUser = assignByUser;
        this.createAt = createAt;
        this.createBy = createBy;
        this.updateBy = updateBy;
        this.updateAt = updateAt;
        this.deleteBy = deleteBy;
        this.deleteAt = deleteAt;
        this.accountCreatedBy = accountCreatedBy;
        this.accountAssinByUser = accountAssinByUser;
        this.accountDeleteBy = accountDeleteBy;
        this.accountUpdateBy = accountUpdateBy;
    }

    public Timestamp getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Timestamp createAt) {
        this.createAt = createAt;
    }

    public Timestamp getUpdateAt() {
        return updateAt;
    }

    public void setUpdateAt(Timestamp updateAt) {
        this.updateAt = updateAt;
    }

    public Timestamp getDeleteAt() {
        return deleteAt;
    }

    public void setDeleteAt(Timestamp deleteAt) {
        this.deleteAt = deleteAt;
    }

    public int getIdTask() {
        return idTask;
    }

    public void setIdTask(int idTask) {
        this.idTask = idTask;
    }

    public String getTaskType() {
        return taskType;
    }

    public void setTaskType(String taskType) {
        this.taskType = taskType;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public float getProgress() {
        return progress;
    }

    public void setProgress(float progress) {
        this.progress = progress;
    }

    public int getAssignByUser() {
        return assignByUser;
    }

    public void setAssignByUser(int assignByUser) {
        this.assignByUser = assignByUser;
    }

    public int getCreateBy() {
        return createBy;
    }

    public void setCreateBy(int createBy) {
        this.createBy = createBy;
    }

    public int getUpdateBy() {
        return updateBy;
    }

    public void setUpdateBy(int updateBy) {
        this.updateBy = updateBy;
    }

    public int getDeleteBy() {
        return deleteBy;
    }

    public void setDeleteBy(int deleteBy) {
        this.deleteBy = deleteBy;
    }

    public Account getAccountCreatedBy() {
        return accountCreatedBy;
    }

    public void setAccountCreatedBy(Account accountCreatedBy) {
        this.accountCreatedBy = accountCreatedBy;
    }

    public Account getAccountAssinByUser() {
        return accountAssinByUser;
    }

    public void setAccountAssinByUser(Account accountAssinByUser) {
        this.accountAssinByUser = accountAssinByUser;
    }

    public Account getAccountDeleteBy() {
        return accountDeleteBy;
    }

    public void setAccountDeleteBy(Account accountDeleteBy) {
        this.accountDeleteBy = accountDeleteBy;
    }

}
