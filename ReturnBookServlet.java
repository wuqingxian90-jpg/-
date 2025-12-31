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

@WebServlet("/returnBook")
public class ReturnBookServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Connection conn = null;
        try {
            conn = DatabaseUtil.getConnection();
            conn.setAutoCommit(false); // 开启事务

            int bookId = Integer.parseInt(request.getParameter("book_id"));
            String studentId = request.getParameter("student_id");

            // 更新图书状态为未借阅
            String updateBookStatusSQL = "UPDATE books SET status = '未借阅' WHERE book_id = ?";
            PreparedStatement updateBookStmt = conn.prepareStatement(updateBookStatusSQL);
            updateBookStmt.setInt(1, bookId);
            updateBookStmt.executeUpdate();

            // 更新借阅记录的归还日期
            String updateBorrowRecordSQL = "UPDATE borrow_records SET return_date = CURDATE() WHERE book_id = ? AND student_id = ? AND return_date IS NULL";
            PreparedStatement updateRecordStmt = conn.prepareStatement(updateBorrowRecordSQL);
            updateRecordStmt.setInt(1, bookId);
            updateRecordStmt.setString(2, studentId);
            updateRecordStmt.executeUpdate();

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
