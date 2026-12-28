<%-- 
    Document   : task.jsp
    Created on : Nov 2, 2026, 8:35:53 AM
    Author     : Admin
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Danh sách công việc</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/task.css">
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
                    <a href="#" class="menu-item active"><img src="${pageContext.request.contextPath}/images/data.png" alt="Logo"> Bảng công việc</a>
                    <a href="#" class="menu-item"><img src="${pageContext.request.contextPath}/images/wirte.png" alt="Logo">  Chi tiết công việc</a>
                    <a href="accountmanager" class="menu-item"><img src="images/user-cog.svg" alt="icon"> Quản lý tài khoản</a>
                    <a href="#" class="menu-item"><img src="images/settings.svg" alt="icon">️ Cài đặt</a>
                </div>

                <div class="user-profile">
                    <div class="user-avatar">
                        <img src="${pageContext.request.contextPath}/images/avatar.png" alt="Logo">
                    </div>
                    <div class="user-info">
                        <p class="user-name">${sessionScope.acc.name}</p>
                        <p class="user-role"><img src="images/security.svg" alt="icon">${sessionScope.acc.role.roleName}</p>
                    </div>
                    <div class="user-menu">
                        <span>⋮</span>
                    </div>
                </div>
            </div>

            <div class="right-background">
                <div class="top-header">
                    <form class="search-box search-header" action="task" method="get">
                        <img src="images/search.svg" alt="icon">
                        <input type="text" name="key" placeholder="Tìm kiếm tác vụ, nhãn, thành viên...">
                    </form>
                    <div class="icon-header">
                        <button class="icon-btn"><img src="images/bell.svg" alt="Thông báo"></button>
                        <button class="icon-btn"><img src="images/help.svg" alt="Trợ giúp"></button>
                        <div class="user-avatar"><img src="images/avatar.png" alt="Avatar"></div>
                    </div>
                </div>
                <div class="board-container">
                    <div class="board-left">
                        <div class="title-row">
                            <h1 class="board-title">Bảng công việc nhóm</h1>
                            <span class="sprint-title">
                                <span class="dot"></span> Sprint #14 (Hạn chót: 4 ngày tới)
                            </span>
                        </div>
                        <div class="role-notice">
                            <img src="images/shield-lock.svg" alt="icon">
                            <span>Chế độ Quản trị viên (Toàn quyền điều hành)</span>
                        </div>
                    </div>
                    <div class="board-actions">
                        <button class="btn-export">
                            <img src="images/download.svg" alt="icon">
                            <span>Xuất báo cáo</span>
                        </button>
                        <a href="createTask">
                            <button class="btn-create">
                                <img src="images/plus.svg" alt="icon">
                                <span>+Tạo công việc<br>mới</span>
                            </button>
                        </a>
                    </div>
                </div>
                <div class="filter-work">
                    <div class="search-work">
                        <img src="images/text-search.svg" alt="icon">
                        <input type="text" name="keyword" placeholder="Tìm kiếm công việc, người phụ trách, thẻ tag...">
                    </div>
                    <div class="filter-work-type">
                        <button type="button" class="btn-all">Tất cả việc (${totalTasks})</button>
                        <button type="button" class="fill-btn">Của tôi (${myTasksCount})</button>
                        <button type="button" class="fill-btn">Ưu tiên cao (${highPriorityCount})</button>
                        <button type="button" class="fill-btn">Chờ duyệt (${pendingReviewCount})</button>
                    </div>
                </div>

                <div class="dashboard-work">
                    <div class="card-dashboard">
                        <div class="card-info">
                            <span class="card-text">TIẾN ĐỘ SPRINT</span>
                            <div class="card-main">
                                <span class="card-number">${finishPercent}%</span>
                            </div>
                            <p>${completedTasks}/${totalTasks} nhiệm vụ chốt sổ</p>
                        </div>
                    </div>

                    <div class="card-dashboard">
                        <div class="card-info">
                            <span class="card-text">HOÀN THÀNH TUẦN NÀY</span>
                            <div class="card-main">
                                <span class="card-number">${taskCompleThisWeek}</span>
                            </div>
                            <p>Thời gian TB: <fmt:formatNumber value="${avgDays}" maxFractionDigits="1"/> ngày/task</p>
                        </div>
                        <div class="card-icon bg-green">
                            <img src="images/check_circle_outline.svg" alt="icon"/>
                        </div>
                    </div>

                    <div class="card-dashboard">
                        <div class="card-info">
                            <span class="card-text">ĐANG THỰC HIỆN</span>
                            <div class="card-main">
                                <span class="card-number">${completeTask}</span>
                            </div>
                            <p>${todayTasksCount} tác vụ cam kết hôm nay</p>
                        </div>
                        <div class="card-icon bg-blue">
                            <img src="images/computer.svg" alt="icon"/>
                        </div>
                    </div>

                    <div class="card-dashboard">
                        <div class="card-info">
                            <span class="card-text">CẦN REVIEW & QA</span>
                            <div class="card-main">
                                <span class="card-number">${needTask}</span>
                                <span class="card-text-mini">${dateNearDealine} Sắp quá hạn</span>
                            </div>
                            <p>Cần phê duyệt từ Tech Lead</p>
                        </div>
                        <div class="card-icon bg-red">
                            <img src="images/rate_review.svg" alt="icon"/>
                        </div>
                    </div>
                </div>

                <div class="display-work">
                    <c:forEach items="${task}" var="t">
                        <a href="taskedit?id=${t.idTask}" class="task-card-link">
                            <div class="task-card">
                                <div class="task-type">
                                    <span class="badge-tag">${t.taskType}</span>
                                    <span class="badge-prio">${t.priorityName.name}</span>
                                </div>

                                <div class="task-content-row">
                                    <h4 class="task-title">${t.title}</h4>
                                    <p class="task-desc">${t.description}</p>
                                </div>

                                <div class="card-footer">
                                    <span class="meta-item">👤 ${t.accountAssinByUser.name}</span>
                                    <span class="meta-item"><img src="images/calendar-days.svg" alt="icon"/><fmt:formatDate value="${t.createAt}" pattern="dd/MM"/></span>
                                </div>
                            </div>
                        </a>
                    </c:forEach>
                </div>
            </div>
    </body>
</html>
