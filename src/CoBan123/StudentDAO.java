package CoBan123;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class StudentDAO {

    public boolean addStudents(List<Student> students) {
        if (students == null || students.size() < 3) {
            System.out.println("Loi: Can cung cap it nhat 3 sinh vien.");
            return false;
        }

        String sql = "{CALL add_students(?, ?)}";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            try (CallableStatement cs = conn.prepareCall(sql)) {
                for (Student student : students) {
                    if (student == null || student.getName() == null || student.getName().trim().isEmpty()) {
                        throw new SQLException("Ten sinh vien khong duoc rong.");
                    }
                    if (student.getAge() <= 0) {
                        throw new SQLException("Tuoi sinh vien phai lon hon 0.");
                    }
                    cs.setString(1, student.getName().trim());
                    cs.setInt(2, student.getAge());
                    cs.executeUpdate();
                }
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
            System.out.println("Loi khi them danh sach sinh vien: " + e.getMessage());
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

    public boolean updateStudent(int id, String name, int age) {
        if (id <= 0 || name == null || name.trim().isEmpty() || age <= 0) {
            System.out.println("Loi: Du lieu cap nhat khong hop le.");
            return false;
        }

        String sql = "{CALL update_student(?, ?, ?)}";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            int updatedRows;
            try (CallableStatement cs = conn.prepareCall(sql)) {
                cs.setInt(1, id);
                cs.setString(2, name.trim());
                cs.setInt(3, age);
                updatedRows = cs.executeUpdate();
            }

            if (updatedRows == 0) {
                conn.rollback();
                System.out.println("Khong tim thay sinh vien ID = " + id + ". Da rollback.");
                return false;
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException rollbackEx) {
                    System.out.println("Loi rollback: " + rollbackEx.getMessage());
                }
            }
            System.out.println("Loi update_student: " + e.getMessage());
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException closeEx) {
                    System.out.println("Loi dong ket noi: " + closeEx.getMessage());
                }
            }
        }
    }

    public int deleteStudentsByAge(int age) {
        if (age <= 0) {
            System.out.println("Loi: Tuoi phai lon hon 0.");
            return -1;
        }

        String sql = "{CALL delete_students_by_age(?)}";
        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            int deletedRows;
            try (CallableStatement cs = conn.prepareCall(sql)) {
                cs.setInt(1, age);
                deletedRows = cs.executeUpdate();
            }

            conn.commit();
            return deletedRows;
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println("Da rollback transaction do loi.");
                } catch (SQLException rollbackEx) {
                    System.out.println("Loi khi rollback: " + rollbackEx.getMessage());
                }
            }
            System.out.println("Loi khi xoa sinh vien theo tuoi: " + e.getMessage());
            return -1;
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