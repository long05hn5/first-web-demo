<%-- 
    Document   : manageAccount
    Created on : Dec 13, 2026, 1:40:05 PM
    Author     : Admin
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Quản lý tài khoản</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/manage-account.css">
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
                    <a href="#" class="menu-item"><img src="${pageContext.request.contextPath}/images/wirte.png" alt="Logo"> Chi tiết công việc</a>
                    <a href="accountmanager" class="menu-item active"><img src="${pageContext.request.contextPath}/images/user-cog.svg" alt="icon"> Quản lý tài khoản</a>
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

                <div class="manage-header">
                    <div class="manage-header-left">
                        <p class="workspace-label">● WORKSPACE #TF-9428 • KHÔNG GIAN LÀM VIỆC TASKFLOW ENTERPRISE</p>
                        <h1 class="manage-title">Quản lý tài khoản & Phân quyền</h1>
                        <p class="manage-subtitle">Giám sát hoạt động nhân sự, cấp phát vai trò và thiết lập chính sách kiểm soát truy cập hệ thống.</p>
                    </div>
                    <div class="manage-header-right">
                        <div class="rbac-badge">
                            <svg class="rbac-icon" xmlns="http://www.w3.org/2000/svg" viewBox="0 0 24 24" fill="none" stroke="#4338ca" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                            <path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/>
                            <path d="M9 12l2 2 4-4"/>
                            </svg>
                            <div class="rbac-text">
                                <span>Chuẩn bảo mật RBAC</span>
                                <strong>Cấp độ Enterprise L2</strong>
                            </div>
                        </div>
                    </div>
                </div>

                <div class="dashboard-work">
                    <div class="card-dashboard">
                        <div class="card-info">
                            <span class="card-text">Tổng số thành viên</span>
                            <div class="card-main">
                                <span class="card-number"><fmt:formatNumber value="${totalMember}" minIntegerDigits="2"/></span>
                                <span class="card-unit">thành viên</span>
                            </div>
                            <p class="note-green">100% dung lượng gói hiện tại</p>
                        </div>
                        <div class="card-icon bg-purple">
                            <img src="${pageContext.request.contextPath}/images/group.svg" alt="icon">
                        </div>
                    </div>

                    <div class="card-dashboard">
                        <div class="card-info">
                            <span class="card-text">Quản trị viên - Admin</span>
                            <div class="card-main">
                                <span class="card-number num-indigo"><fmt:formatNumber value="${totalAdmin}" minIntegerDigits="2"/></span>
                                <span class="card-unit">người</span>
                            </div>
                            <p>Đã kích hoạt 2FA đầy đủ</p>
                        </div>
                        <div class="card-icon bg-indigo">
                            <img src="${pageContext.request.contextPath}/images/admin_panel_settings.svg" alt="icon">
                        </div>
                    </div>

                    <div class="card-dashboard">
                        <div class="card-info">
                            <span class="card-text">Thành viên - Member</span>
                            <div class="card-main">
                                <span class="card-number"><fmt:formatNumber value="${totalUser}" minIntegerDigits="2"/></span>
                                <span class="card-unit">người</span>
                            </div>
                            <p>${activeThisWeek}/${totalMember} đang hoạt động tuần này</p>
                        </div>
                        <div class="card-icon bg-blue">
                            <img src="${pageContext.request.contextPath}/images/badge.svg" alt="icon">
                        </div>
                    </div>

                    <div class="card-dashboard">
                        <div class="card-info">
                            <span class="card-text">Lời mời đang chờ</span>
                            <div class="card-main">
                                <span class="card-number num-blue"><fmt:formatNumber value="${totalPending}" minIntegerDigits="2"/></span>
                                <span class="card-unit">lời mời</span>
                            </div>
                            <p class="note-blue">Hết hạn trong 48 giờ tới</p>
                        </div>
                        <div class="card-icon bg-blue-light">
                            <img src="${pageContext.request.contextPath}/images/email.svg" alt="icon">
                        </div>
                    </div>
                </div>

                <div class="table-container">
                    <div class="table-toolbar">
                        <form class="toolbar-search" action="accountmanager" method="get">
                            <img src="${pageContext.request.contextPath}/images/search.svg" alt="icon">
                            <input type="text" name="keyword" value="${param.keyword}" placeholder="Tìm kiếm theo tên, email...">
                        </form>

                        <select class="toolbar-select" name="roleId">
                            <option value="">Tất cả vai trò</option>
                            <option value="1">Admin</option>
                            <option value="2">Member</option>
                        </select>

                        <div class="toolbar-tabs">
                            <a href="accountmanager" class="tab-item active">Toàn bộ</a>
                            <a href="accountmanager?status=online" class="tab-item">Online (${totalUser})</a>
                        </div>

                        <a href="#" class="btn-export-report">
                            <img src="${pageContext.request.contextPath}/images/download.svg" alt="icon">
                            Xuất báo cáo (CSV/Excel)
                        </a>

                        <a href="#" class="btn-invite">
                            + Mời thành viên mới
                        </a>
                    </div>

                    <table class="account-table">
                        <thead>
                            <tr>
                                <th>THÀNH VIÊN</th>
                                <th>VAI TRÒ &amp; PHÂN QUYỀN</th>
                                <th>TRẠNG THÁI</th>
                                <th>TASK ĐANG PHỤ TRÁCH</th>
                                <th>HOẠT ĐỘNG GẦN NHẤT</th>
                                <th class="col-action">HÀNH ĐỘNG</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${accountList}" var="a">
                                <tr>
                                    <td>
                                        <div class="member-cell">
                                            <div class="member-avatar">
                                                <img src="${pageContext.request.contextPath}/images/avatar.png" alt="Avatar">
                                                <span class="status-dot ${a.status ? 'dot-green' : 'dot-gray'}"></span>
                                            </div>
                                            <div class="member-info">
                                                <p class="member-name">${a.name}</p>
                                                <p class="member-email">${a.email}</p>
                                            </div>
                                        </div>
                                    </td>

                                    <td>
                                        <c:choose>
                                            <c:when test="${a.role.roleName eq 'Admin'}">
                                                <span class="role-badge role-admin">${a.role.roleName}</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="role-badge role-member">${a.role.roleName}</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>

                                    <td>
                                        <c:choose>
                                            <c:when test="${a.status}">
                                                <span class="status-badge status-online">
                                                    <span class="badge-dot dot-green"></span> Đang online
                                                </span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="status-badge status-away">
                                                    <span class="badge-dot dot-gray"></span> Vắng mặt
                                                </span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>

                                    <td>
                                        <c:choose>
                                            <c:when test="${a.taskCount > 0}">
                                                <span class="task-count">${a.taskCount} tasks</span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="task-empty">— Chưa gán —</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>

                                    <td>
                                        <div class="activity-cell">
                                            <c:choose>
                                                <c:when test="${not empty a.lastLogin}">
                                                    <p class="activity-time">
                                                        <fmt:formatDate value="${a.lastLogin}" pattern="dd/MM/yyyy HH:mm"/>
                                                    </p>
                                                    <p class="activity-desc">Đăng nhập hệ thống</p>
                                                </c:when>
                                                <c:otherwise>
                                                    <p class="activity-time">Chưa đăng nhập</p>
                                                    <p class="activity-desc">Chưa có hoạt động</p>
                                                </c:otherwise>
                                            </c:choose>
                                        </div>
                                    </td>

                                    <td class="col-action">
                                        <div class="action-buttons">
                                            <a href="#" class="action-btn" title="Phân quyền">
                                                <img src="${pageContext.request.contextPath}/images/tune.svg" alt="Phân quyền">
                                            </a>
                                            <a href="#" class="action-btn" title="Chuyển vai trò">
                                                <img src="${pageContext.request.contextPath}/images/swap_horiz.svg" alt="Chuyển vai trò">

                                            </a>
                                            <c:choose>
                                                <c:when test="${a.role.roleName eq 'Admin'}">
                                                    <a href="#" class="action-btn" title="Thêm tùy chọn">
                                                        <img src="${pageContext.request.contextPath}/images/more_horiz.svg" alt="Thêm">
                                                    </a>
                                                </c:when>
                                                <c:otherwise>
                                                    <a href="#" class="action-btn" title="Khóa tài khoản">
                                                        <img src="${pageContext.request.contextPath}/images/lock.svg" alt="Khóa tài khoản">
                                                    </a>
                                                </c:otherwise>
                                            </c:choose>
                                        </div>
                                    </td>
                                </tr>
                            </c:forEach>                            
                        </tbody>                     
                    </table>
                </div>
                <div class="matrix-card">
                    <div class="matrix-header">
                        <div>
                            <h2 class="matrix-title">Ma trận phân quyền RBAC (Permission Matrix)</h2>
                            <p class="matrix-subtitle">Chi tiết quyền truy cập và thao tác theo từng vai trò trong không gian làm việc.</p>
                        </div>
                        <span class="matrix-infor">
                            <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                            <rect x="3" y="3" width="18" height="18" rx="2"/>
                            <line x1="3" y1="9" x2="21" y2="9"/>
                            <line x1="9" y1="9" x2="9" y2="21"/>
                            <line x1="15" y1="9" x2="15" y2="21"/>
                            </svg>
                            2 cấp độ vai trò
                        </span>
                    </div>
                    <table class="matrix-table">
                        <thead>
                            <tr>
                                <th>TÍNH NĂNG / QUYỀN HẠN</th>
                                <th>ADMIN (QUẢN TRỊ)</th>
                                <th>MEMBER (THÀNH VIÊN)</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${listR}" var="admin">
                                <c:if test="${admin.roleName eq 'Admin'}">
                                    <c:set var="member" value="${null}"/>
                                    <c:forEach items="${listR}" var="r">
                                        <c:if test="${r.resourceName eq admin.resourceName and r.roleName eq 'Member'}">
                                            <c:set var="member" value="${r}"/>
                                        </c:if>
                                    </c:forEach>

                                    <tr>
                                        <td>Xem ${admin.resourceName}</td>
                                        <td>
                                            <form action="accountmanager" method="post">
                                                <input type="hidden" name="id" value="${admin.id}">
                                                <input type="hidden" name="var" value="read">
                                                <input type="checkbox" class="perm-checkbox" name="value" value="true"
                                                       ${admin.canRead ? 'checked' : ''} onchange="this.form.submit()">
                                            </form>
                                        </td>
                                        <td>
                                            <c:if test="${not empty member}">
                                                <form action="accountmanager" method="post">
                                                    <input type="hidden" name="id" value="${member.id}">
                                                    <input type="hidden" name="var" value="read">
                                                    <input type="checkbox" class="perm-checkbox" name="value" value="true"
                                                           ${member.canRead ? 'checked' : ''} onchange="this.form.submit()">
                                                </form>
                                            </c:if>
                                        </td>
                                    </tr>

                                    <tr>
                                        <td>Tạo ${admin.resourceName}</td>
                                        <td>
                                            <form action="accountmanager" method="post">
                                                <input type="hidden" name="id" value="${admin.id}">
                                                <input type="hidden" name="var" value="create">
                                                <input type="checkbox" class="perm-checkbox" name="value" value="true"
                                                       ${admin.canCreate ? 'checked' : ''} onchange="this.form.submit()">
                                            </form>
                                        </td>
                                        <td>
                                            <c:if test="${not empty member}">
                                                <form action="accountmanager" method="post">
                                                    <input type="hidden" name="id" value="${member.id}">
                                                    <input type="hidden" name="var" value="create">
                                                    <input type="checkbox" class="perm-checkbox" name="value" value="true"
                                                           ${member.canCreate ? 'checked' : ''} onchange="this.form.submit()">
                                                </form>
                                            </c:if>
                                        </td>
                                    </tr>

                                    <tr>
                                        <td>Sửa ${admin.resourceName}</td>
                                        <td>
                                            <form action="accountmanager" method="post">
                                                <input type="hidden" name="id" value="${admin.id}">
                                                <input type="hidden" name="var" value="update">
                                                <input type="checkbox" class="perm-checkbox" name="value" value="true"
                                                       ${admin.canUpdate ? 'checked' : ''} onchange="this.form.submit()">
                                            </form>
                                        </td>
                                        <td>
                                            <c:if test="${not empty member}">
                                                <form action="accountmanager" method="post">
                                                    <input type="hidden" name="id" value="${member.id}">
                                                    <input type="hidden" name="var" value="update">
                                                    <input type="checkbox" class="perm-checkbox" name="value" value="true"
                                                           ${member.canUpdate ? 'checked' : ''} onchange="this.form.submit()">
                                                </form>
                                            </c:if>
                                        </td>
                                    </tr>

                                    <tr>
                                        <td>Xóa ${admin.resourceName}</td>
                                        <td>
                                            <form action="accountmanager" method="post">
                                                <input type="hidden" name="id" value="${admin.id}">
                                                <input type="hidden" name="var" value="delete">
                                                <input type="checkbox" class="perm-checkbox" name="value" value="true"
                                                       ${admin.canDelete ? 'checked' : ''} onchange="this.form.submit()">
                                            </form>
                                        </td>
                                        <td>
                                            <c:if test="${not empty member}">
                                                <form action="accountmanager" method="post">
                                                    <input type="hidden" name="id" value="${member.id}">
                                                    <input type="hidden" name="var" value="delete">
                                                    <input type="checkbox" class="perm-checkbox" name="value" value="true"
                                                           ${member.canDelete ? 'checked' : ''} onchange="this.form.submit()">
                                                </form>
                                            </c:if>
                                        </td>
                                    </tr>
                                </c:if>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
    </body>
</html>
