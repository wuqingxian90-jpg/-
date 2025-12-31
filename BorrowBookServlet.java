package pack;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/borrowBook")
public class BorrowBookServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Connection conn = null;
        try {
            conn = DatabaseUtil.getConnection();
            conn.setAutoCommit(false); // 开启事务

            int bookId = Integer.parseInt(request.getParameter("book_id"));
            String studentId = request.getParameter("student_id");

            // 更新图书状态为已借阅
            String updateBookStatusSQL = "UPDATE books SET status = '已借阅' WHERE book_id = ?";
            PreparedStatement updateBookStmt = conn.prepareStatement(updateBookStatusSQL);
            updateBookStmt.setInt(1, bookId);
            updateBookStmt.executeUpdate();

            // 插入借阅记录
            String insertBorrowRecordSQL = "INSERT INTO borrow_records (book_id, student_id, borrow_date) VALUES (?, ?, CURDATE())";
            PreparedStatement insertStmt = conn.prepareStatement(insertBorrowRecordSQL);
            insertStmt.setInt(1, bookId);
            insertStmt.setString(2, studentId);
            insertStmt.executeUpdate();

            conn.commit(); // 提交事务
            response.sendRedirect("bookList.jsp");
        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try {
                    conn.rollback(); // 回滚事务
                } catch (SQLException rollbackEx) {
                    rollbackEx.printStackTrace();
                }
            }
        } finally {
            try {
                if (conn != null) {
                    conn.close(); // 关闭连接
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
