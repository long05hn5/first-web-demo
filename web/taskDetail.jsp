<%-- 
    Document   : taskDetail
    Created on : Nov 24, 2026, 7:22:46 PM
    Author     : Admin
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/task-detail.css">
    </head>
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
                <a href="#" class="menu-item"><img src="images/user-cog.svg" alt="icon"> Quản lý tài khoản</a>
                <a href="#" class="menu-item"><img src="images/settings.svg" alt="icon">️ Cài đặt</a>
            </div>

            <div class="user-profile">
                <div class="user-avatar">
                    <img src="${pageContext.request.contextPath}/images/avatar.png" alt="Logo">
                </div>
                <div class="user-info">
                    <p class="user-name">${sessionScope.acc.name}</p>
                    <p class="user-role"><img src="images/security.svg" alt="icon">${sessionScope.acc.role}</p>
                </div>
                <div class="user-menu">
                    <span>⋮</span>
                </div>
            </div>
        </div>
        <div></div>
    </div>
</body>
</html>
