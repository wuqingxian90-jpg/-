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

@WebServlet("/addBook")
public class AddBookServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String publisher = request.getParameter("publisher");
        int year = Integer.parseInt(request.getParameter("year"));
        int stock = Integer.parseInt(request.getParameter("stock"));

        try {
            Connection conn = DatabaseUtil.getConnection();
            String sql = "INSERT INTO books (title, author, publisher, year, stock, status) VALUES (?, ?, ?, ?, ?, 'Î´½èÔÄ')";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.setString(3, publisher);
            stmt.setInt(4, year);
            stmt.setInt(5, stock);
            stmt.executeUpdate();

            response.sendRedirect("bookList.jsp");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
