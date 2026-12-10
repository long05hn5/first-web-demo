<%-- 
    Document   : abc
    Created on : Oct 15, 2026, 9:12:33 PM
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">

    </head>

    <body>
        <div class="background">
            <!--Background bên trái-->
            <div class="left-background">
                <div class="brand-page">
                    <div class="brand-icon">
                        <img src="${pageContext.request.contextPath}/images/home.png" alt="Logo">
                    </div>
                    <div class="brand-text">
                        <span class="brand-title">TaskFlow</span>
                        <span class="brand-sub">ENTERPRISE WORKSPACE</span>
                    </div>
                </div>
                <div class="security-page">
                    <span>🛡️ Kiến trúc bảo mật RBAC & Đồng bộ thời gian thực</span>
                </div>
                <div class="title-page">
                    <div class="title-page-heading">
                        <h1>Hệ thống cộng tác & Quản lý công việc thông minh cho doanh nghiệp</h1>
                    </div>
                    <div class="title-page-desc">
                        <p>Tối ưu hóa quy trình phân chia trách nhiệm, theo dõi tiến độ đa phòng ban và kích hoạt năng suất đột phá trong từng nhịp sprint.</p>
                    </div>
                </div>
            </div> 

            <!--Background bên phải-->
            <div class="right-background">
                <div class="right-content">
                    <div class="header">
                        <!--header web-->
                        <div class="header_box">
                            <p class="tag_header">➡ CỔNG TRUY CẬP TẬP TRUNG</p>
                            <h1 class="title_login">Đăng nhập vào Workspace</h1>
                            <p class="title_welcome">Chào mừng bạn quay trở lại với giải pháp quản trị TaskFlow.</p>
                        </div>
                        <!--role selection-->
                        <div class="role_selection">
                            <label class="role_work">VAI TRÒ PHIÊN LÀM VIỆC</label>
                            <div class="role_choosen">
                                <input type="radio" id="nut1" name="role" value="MEMBER" checked>
                                <label for="nut1">Nhân viên (Member)</label>

                                <input type="radio" id="nut2" name="role" value="ADMIN">
                                <label for="nut2">Quản trị (Admin)</label>
                            </div>
                        </div>
                    </div>

                    <form action="HelloWorldServlet" method="post">
                        <div class="form_row">
                            <label class="form_label" for="name">Tên đăng nhập</label>
                            <input class="form_input" type="text" name="userName">  
                        </div>

                        <div class="form_row">
                            <div class="form_password">
                                <label class="form_label" for="password">Mật khẩu</label>
                                <a class="forget_password" href="">Quên mật khẩu?</a>
                            </div>
                            <input class="form_input" type="password" name="password">
                        </div>
                        <div class="remember_account">
                            <input type="checkbox" id="rem" name="remAcc" value="REMEMBER">
                            <label for="rem">Ghi nhớ đăng nhập trên thiết bị này(30 ngày)</label>
                        </div>
                        <input class="btn" type="submit" value="Đăng nhập vào Workspace ➡">
                    </form>
                    <div class="authority_announcement">
                        <span class="author_icon">🛡️</span>
                        <p class="author_title">
                            <span class="author_title_bold">Minh bạch quyền hạn:</span>
                            <span class="author_title_notbold">Tài khoản Admin có toàn quyền thiết lập nhóm, phân bổ ngân sách & quản trị thành viên. Tài khoản Member tập trung triển khai và báo cáo kết quả sprint.</span>
                        </p>
                    </div>
                    <div class="title_bottom"> 
                        <span>2025 TaskFlow Inc. Bảo lưu mọi bản quyền</span>
                    </div>
                    <div class="support">
                        <p class="support_pointer">Điều khoản dịch vụ</p>
                        <p>•</p>
                        <p class="support_pointer">Chính sách bảo mật</p>
                        <p>•</p>
                        <p class="support_pointer">✆ Hỗ trợ 24/7</p>
                    </div>
                    <%
                        String result = (String)request.getAttribute("result");
                        String account = (String)request.getAttribute("account");    
                    %>
                </div>
            </div>
        </div>
    </body>
</html>
