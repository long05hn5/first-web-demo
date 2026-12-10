<form action="${empty task ? 'createTask' : 'taskedit'}" method="post">
    <c:if test="${not empty task}">
        <input type="hidden" name="id" value="${task.idTask}">
        </form>

        <div class="top-header">
            <form class="search-box search-header" action="task" method="get">
                <img src="images/search.svg" alt="icon">
                <input type="text" name="key" placeholder="Tìm ki?m tác v?, nhãn, thành viên...">
            </form>
            <div class="icon-header">
                <button class="icon-btn"><img src="images/bell.svg" alt="Thông báo"></button>
                <button class="icon-btn"><img src="images/help.svg" alt="Tr? giúp"></button>
                <div class="user-avatar"><img src="images/avatar.png" alt="Avatar"></div>
            </div>
        </div>


        <!--                                <div class="subtask-add">
                                            <input type="text" name="newSubtaskTitle" class="new-subtask-input"
                                                   placeholder="Nh?p tên ??u vi?c con m?i...">
                                            <button type="submit" name="actionType" value="addSubtask" class="btn-add-subtask">+ Thêm ??u vi?c con</button>
                                        </div>-->