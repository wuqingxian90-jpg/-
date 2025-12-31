<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="pack.*, java.util.*" %>
<html>
<head>
    <title>图书馆管理系统 - 图书列表</title>
</head>
<body>
    <h1>图书列表</h1>
    <table border="1">
        <thead>
            <tr>
                <th>书名</th>
                <th>作者</th>
                <th>出版社</th>
                <th>出版年份</th>
                <th>库存</th>
                <th>借阅情况</th>
                <th>操作</th>
            </tr>
        </thead>
        <tbody>
            <% 
                List<Book> bookList = (List<Book>) request.getAttribute("bookList");
                if (bookList == null || bookList.isEmpty()) {
            %>
                <tr>
                    <td colspan="7">没有找到图书。</td>
                </tr>
            <% 
                } else {
                    for (Book book : bookList) {
            %>
                <tr>
                    <td><%= book.getTitle() %></td>
                    <td><%= book.getAuthor() %></td>
                    <td><%= book.getPublisher() %></td>
                    <td><%= book.getYear() %></td>
                    <td><%= book.getStock() %></td>
                    <td><%= book.getStatus() %></td>
                    <td>
                        <%-- 操作按钮 --%>
                        <form action="borrowBook" method="post">
                            <input type="hidden" name="book_id" value="<%= book.getBookId() %>">
                            <input type="text" name="student_id" placeholder="学号">
                            <input type="submit" value="借书">
                        </form>
                        <form action="returnBook" method="post">
                            <input type="hidden" name="book_id" value="<%= book.getBookId() %>">
                            <input type="text" name="student_id" placeholder="学号">
                            <input type="submit" value="还书">
                        </form>
                        <form action="deleteBook" method="post">
                            <input type="hidden" name="book_id" value="<%= book.getBookId() %>">
                            <input type="submit" value="删除">
                        </form>
                    </td>
                </tr>
            <% 
                    }
                }
            %>
        </tbody>
    </table>
    <hr>
    <h2>添加图书</h2>
    <form action="addBook" method="post">
        <label for="title">书名：</label><input type="text" name="title" required><br>
        <label for="author">作者：</label><input type="text" name="author" required><br>
        <label for="publisher">出版社：</label><input type="text" name="publisher" required><br>
        <label for="year">出版年份：</label><input type="number" name="year" required><br>
        <label for="stock">库存：</label><input type="number" name="stock" required><br>
        <input type="submit" value="添加图书">
    </form>
</body>
</html>
