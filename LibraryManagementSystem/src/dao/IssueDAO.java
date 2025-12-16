package dao;

import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class IssueDAO {

    // ISSUE BOOK
    public static void issueBook(int bookId) {
        String issueSql = """
            INSERT INTO issue_records (book_id, issue_date, due_date)
            VALUES (?, ?, ?)
        """;

        String updateQty = """
            UPDATE books SET quantity = quantity - 1
            WHERE book_id = ? AND quantity > 0
        """;

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps1 = con.prepareStatement(updateQty);
            ps1.setInt(1, bookId);

            if (ps1.executeUpdate() == 0) {
                System.out.println("Book not available");
                return;
            }

            PreparedStatement ps2 = con.prepareStatement(issueSql);
            ps2.setInt(1, bookId);
            ps2.setDate(2, java.sql.Date.valueOf(LocalDate.now()));
            ps2.setDate(3, java.sql.Date.valueOf(LocalDate.now().plusDays(7)));
            ps2.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // RETURN BOOK
    public static void returnBook(int issueId) {
        String selectSql = "SELECT book_id, due_date FROM issue_records WHERE issue_id=?";
        String updateIssue = """
            UPDATE issue_records
            SET return_date=?, fine=?
            WHERE issue_id=?
        """;
        String updateQty = "UPDATE books SET quantity = quantity + 1 WHERE book_id=?";

        try (Connection con = DBConnection.getConnection()) {

            PreparedStatement ps = con.prepareStatement(selectSql);
            ps.setInt(1, issueId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int bookId = rs.getInt("book_id");
                LocalDate dueDate = rs.getDate("due_date").toLocalDate();
                LocalDate returnDate = LocalDate.now();

                long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
                double fine = daysLate > 0 ? daysLate * 5 : 0;

                PreparedStatement ps1 = con.prepareStatement(updateIssue);
                ps1.setDate(1, java.sql.Date.valueOf(returnDate));
                ps1.setDouble(2, fine);
                ps1.setInt(3, issueId);
                ps1.executeUpdate();

                PreparedStatement ps2 = con.prepareStatement(updateQty);
                ps2.setInt(1, bookId);
                ps2.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
