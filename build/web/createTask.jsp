<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Tạo & Cập nhật công việc</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/create-task.css">
    </head>

    <body>
        <div class="background">
            <div class="left-background">
                <div class="brand-page">
                    <div class="brand-icon">
                        <img src="${pageContext.request.contextPath}/images/taskIcon.png" alt="Logo">
                    </div>
                    <div class="brand-text">
                        <p class="brand-text-first">TaskFlow</p>
                        <p class="brand-text-second">ENTERPRISE SUITE</p>
                    </div>
                </div>

                <div class="enterprise-title">
                    <div class="enterprise-icon">
                        <img src="${pageContext.request.contextPath}/images/taskIcon.png" alt="Workspace">
                    </div>
                    <div class="enterprise-text">
                        <p class="enterprise-text-first">TaskFlow Enterprise</p>
                        <p class="enterprise-text-second">Không gian làm việc</p>
                    </div>
                </div>

                <div class="select-detail">
                    <a href="task" class="menu-item"><img src="${pageContext.request.contextPath}/images/data.png" alt="Logo"> Bảng công việc</a>
                    <a href="#" class="menu-item active"><img src="${pageContext.request.contextPath}/images/wirte.png" alt="Logo"> Chi tiết công việc</a>
                    <a href="accountmanager" class="menu-item"><img src="${pageContext.request.contextPath}/images/user-cog.svg" alt="icon"> Quản lý tài khoản</a>
                    <a href="#" class="menu-item"><img src="${pageContext.request.contextPath}/images/settings.svg" alt="icon"> Cài đặt</a>
                </div>

                <div class="user-profile">
                    <div class="user-avatar">
                        <img src="${pageContext.request.contextPath}/images/avatar.png" alt="Logo">
                    </div>
                    <div class="user-info">
                        <p class="user-name">${sessionScope.acc.name}</p>
                        <p class="user-role"><img src="${pageContext.request.contextPath}/images/security.svg" alt="icon">${sessionScope.acc.role.roleName}</p>
                    </div>
                    <div class="user-menu">
                        <span>⋮</span>
                    </div>
                </div>
            </div>

            <div class="right-background">
                <div class="top-header">
                    <form class="search-box search-header" action="task" method="get">
                        <img src="${pageContext.request.contextPath}/images/search.svg" alt="icon">
                        <input type="text" name="key" value="${param.key}" placeholder="Tìm kiếm tác vụ, nhãn, thành viên...">
                    </form>

                    <div class="icon-header">
                        <button type="button" class="icon-btn">
                            <img src="${pageContext.request.contextPath}/images/bell.svg" alt="Notification">
                        </button>
                        <button type="button" class="icon-btn">
                            <img src="${pageContext.request.contextPath}/images/help.svg" alt="Help">
                        </button>
                        <div class="user-avatar">
                            <img src="${pageContext.request.contextPath}/images/avatar.png" alt="Avatar">
                        </div>
                    </div>
                </div>

                <form action="${empty task ? 'createTask' : 'taskedit'}" method="post">
                    <c:if test="${not empty task}">
                        <input type="hidden" name="id" value="${task.idTask}">
                    </c:if>

                    <div class="title-update">
                        <div class="left-title">
                            <div class="progress-web">
                                <span>Trang chủ > Bảng công việc > Tạo / Cập nhật công việc <c:if test="${not empty task}">(#TASK-${task.idTask})</c:if></span>
                                </div>
                                <div class="title-header">
                                    <h1>Tạo & Cập nhật công việc</h1>
                                    <span class="status-mode">⇄ ${empty task ? 'Chế độ: Tạo mới' : 'Chế độ: Cập nhật'}</span>
                            </div>
                        </div>

                        <div class="title-button">
                            <a href="task" class="btn-cancel">Hủy bỏ</a>
                            <c:if test="${(empty task and canCreateTask) or (not empty task and canUpdateTask)}">
                                <button class="btn-save" type="submit" name="actionType" value="draft">Lưu nháp</button>
                                <button class="btn-submit" type="submit" name="actionType" value="publish">▷ Lưu & Giao việc</button>
                            </c:if>
                            <c:if test="${not empty task and canDeleteTask}">
                                <a href="deleteTask?id=${task.idTask}" class="btn-delete"
                                   onclick="return confirm('Bạn có muốn xóa công việc này?')">Xóa</a>
                            </c:if>
                        </div>

                    </div>


                    <div class="task-content">
                        <div class="left-section">


                            <div class="box-item title-box">
                                <label class="box-title" for="taskTitle">TÊN CÔNG VIỆC</label>
                                <input type="text" id="taskTitle" name="title" class="title-input"
                                       placeholder="Nhập tên công việc..." value="${task.title}" required>
                            </div>

                            <div class="box-item desc-box">
                                <div class="desc-head">
                                    <label class="box-title" for="taskDesc">MÔ TẢ CHI TIẾT</label>
                                    <span class="desc-note">Hỗ trợ Markdown</span>
                                </div>
                                <textarea id="taskDesc" name="description" class="desc-input" rows="6"
                                          placeholder="Nhập mô tả chi tiết công việc...">${task.description}</textarea>
                            </div>

                            <div class="box-item subtask-box">
                                <label class="box-title">DANH SÁCH CÔNG VIỆC CON (SUBTASKS)</label>

                                <div class="subtask-list">
                                    <c:forEach var="sub" items="${subtasks}">
                                        <div class="subtask-row ${sub.status == 3 ? 'done' : ''}">

                                            <input type="hidden" name="subId" value="${sub.idTask}">
                                            <input type="checkbox" name="${sub.idTask}" value="3" ${sub.status == 3 ? 'checked' : ''}>
                                            <input type="hidden" name="${sub.idTask}" value="1">
                                            <p>${sub.title}</p>
                                            <c:if test="${canDeleteTask}">
                                                <a href="deleteTask?id=${sub.idTask}&parentId=${task.idTask}" class="btn-delete-sub"
                                                   onclick="return confirm('Bạn có muốn xóa công việc con này?')">X</a>
                                            </c:if>
                                        </div>

                                    </c:forEach>
                                </div>

                                <div class="progress-subtask">
                                    <div class="progress-info">
                                        <span>Tiến độ hoàn thành</span>
                                        <span><fmt:formatNumber value="${empty task ? 0 : task.progress}" maxFractionDigits="0"/>%</span>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <!-- Status Task -->                            
                        <div class="right-section">
                            <div class="box-item status-box">
                                <label class="box-title" for="statusSelect">TRẠNG THÁI</label>
                                <select id="statusSelect" name="status" class="status-select">
                                    <c:forEach var="st" items="${listStatus}">
                                        <option value="${st.idStatus}" ${task.statusName.idStatus == st.idStatus ? 'selected' : ''}>${st.name}</option>
                                    </c:forEach>
                                </select>

                                <!-- Priority Task -->
                                <label class="box-title" style="margin-top: 18px;">ĐỘ ƯU TIÊN</label>
                                <div class="priority-box">
                                    <label class="priority-btn prio-low">
                                        <input type="radio" name="priority" value="4" ${task.priority == 4 ? 'checked' : ''}>
                                        <span><i class="prio-dot"></i> Thấp</span>
                                    </label>
                                    <label class="priority-btn prio-medium">
                                        <input type="radio" name="priority" value="3" ${empty task || task.priority == 3 ? 'checked' : ''}>
                                        <span><i class="prio-dot"></i> Trung bình</span>
                                    </label>
                                    <label class="priority-btn prio-high">
                                        <input type="radio" name="priority" value="2" ${task.priority == 2 ? 'checked' : ''}>
                                        <span><i class="prio-dot"></i> Cao</span>
                                    </label>
                                    <label class="priority-btn prio-urgent">
                                        <input type="radio" name="priority" value="1" ${task.priority == 1 ? 'checked' : ''}>
                                        <span><i class="prio-dot"></i> Khẩn cấp</span>
                                    </label>
                                </div>
                            </div>

                            <!--ListUserWork -->
                            <div class="box-item member-box">
                                <label class="box-title" for="assignId">NGƯỜI THỰC HIỆN</label>
                                <select name="assignId" id="assignId" class="status-select">
                                    <c:forEach var="u" items="${listAccount}">
                                        <option value="${u.id}" ${not empty task && u.id == task.assignByUser ? 'selected' : ''}>
                                            ${u.name}
                                        </option>
                                    </c:forEach>
                                </select>

                                <label class="box-title" style="margin-top: 18px;">NGƯỜI GIAO VIỆC (REPORTER)</label>
                                <div class="member-item">
                                    <span class="member-name">
                                        ${empty task ? sessionScope.acc.name : task.accountCreatedBy.name}
                                    </span>
                                    <span class="member-role admin">
                                        ${empty task ? sessionScope.acc.role.roleName : task.accountCreatedBy.role.roleName}
                                    </span>
                                </div>
                            </div>

                            <!-- Deadline -->
                            <div class="box-item deadline-box">
                                <label class="box-title" for="deadlineInput">THỜI HẠN HOÀN TẤT</label>
                                <input type="datetime-local" id="deadlineInput" name="deadline" class="deadline-input"
                                       value="<fmt:formatDate value='${task.deadline}' pattern='yyyy-MM-dd\'T\'HH:mm'/>" required>

                                <label class="box-title" style="margin-top: 18px;">SPRINT & PHÂN LOẠI</label>

                                <div class="sprint-tags">
                                    <span class="sprint-tag tag-design">Thiết kế UX/UI</span>
                                    <span class="sprint-tag tag-access">Quyền truy cập</span>
                                    <span class="sprint-tag tag-number">Sprint #${empty selectedSprintId ? '1' : selectedSprintId}</span>
                                </div>
                            </div>

                            <div class="permission-box">
                                <div class="permission-icon">
                                    <img src="${pageContext.request.contextPath}/images/security.svg" alt="Security">
                                </div>
                                <div class="permission-text">
                                    <strong>Phân quyền thao tác (RBAC)</strong>
                                    <p>Admin có toàn quyền chỉnh sửa & xóa task; Member chỉ cập nhật tiến độ và bình luận.</p>
                                </div>
                            </div>
                        </div>
                    </div>
                </form>
            </div>
        </div>
    </body>
</html>