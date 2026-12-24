package CoBan4;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

public class AccountDAO {

    public boolean transferFunds(int fromAccountId, int toAccountId, BigDecimal amount) {
        if (fromAccountId <= 0 || toAccountId <= 0) {
            System.out.println("Loi: ID tai khoan phai lon hon 0.");
            return false;
        }
        if (fromAccountId == toAccountId) {
            System.out.println("Loi: Khong the chuyen tien cho chinh tai khoan dang chon.");
            return false;
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            System.out.println("Loi: So tien chuyen phai lon hon 0.");
            return false;
        }

        String sql = "{CALL transfer_funds(?, ?, ?)}";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            try (CallableStatement cs = conn.prepareCall(sql)) {
                cs.setInt(1, fromAccountId);
                cs.setInt(2, toAccountId);
                cs.setBigDecimal(3, amount);
                cs.execute();
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println("Da rollback transaction do loi.");
                } catch (SQLException rollbackEx) {
                    System.out.println("Loi khi rollback: " + rollbackEx.getMessage());
                }
            }
            System.out.println("Loi chuyen tien: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException closeEx) {
                    System.out.println("Loi khi dong ket noi: " + closeEx.getMessage());
                }
            }
        }
    }
}