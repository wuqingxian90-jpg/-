package pack;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.RequestDispatcher;

@WebServlet("/bookList")
public class BookListServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Book> bookList = new ArrayList<>();
        Connection conn = null;

        try {
            conn = DatabaseUtil.getConnection();
            String sql = "SELECT * FROM books";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                int bookId = rs.getInt("book_id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                String publisher = rs.getString("publisher");
                int year = rs.getInt("year");
                int stock = rs.getInt("stock");

                // ²éÑ¯½èÔÄ¼ÇÂ¼
                String borrowSql = "SELECT student_id FROM borrow_records WHERE book_id = ? AND return_date IS NULL";
                PreparedStatement borrowStmt = conn.prepareStatement(borrowSql);
                borrowStmt.setInt(1, bookId);
                ResultSet borrowRs = borrowStmt.executeQuery();

                List<String> borrowers = new ArrayList<>();
                while (borrowRs.next()) {
                    borrowers.add(borrowRs.getString("student_id"));
                }

                String status = borrowers.isEmpty() ? "Î´½èÔÄ" : String.join(", ", borrowers);

                Book book = new Book(bookId, title, author, publisher, year, stock, status);
                bookList.add(book);
            }

            request.setAttribute("bookList", bookList);
            RequestDispatcher dispatcher = request.getRequestDispatcher("bookList.jsp");
            dispatcher.forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
