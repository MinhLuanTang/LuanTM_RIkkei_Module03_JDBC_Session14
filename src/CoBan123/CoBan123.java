package CoBan123;

import java.util.ArrayList;
import java.util.List;

import java.util.Scanner;

public class CoBan123 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n===== MENU QUAN LY SINH VIEN =====");
            System.out.println("1. Bai tap 1: Them danh sach sinh vien (Transaction)");
            System.out.println("2. Bai tap 2: Cap nhat thong tin sinh vien (Transaction)");
            System.out.println("3. Bai tap 3: Xoa sinh vien theo tuoi (Transaction)");
            System.out.println("4. Thoat");
            System.out.print("Chon chuc nang (1-3): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    runAddStudents(dao);
                    break;
                case "2":
                    runUpdateStudent(scanner, dao);
                    break;
                case "3":
                    runDeleteStudentsByAge(scanner, dao);
                    break;
                case "4":
                    System.out.println("Da thoat chuong trinh.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lua chon khong hop le, vui long nhap tu 1 den 3.");
            }
        }
    }

    private static void runAddStudents(StudentDAO dao) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Nguyen Van An", 20));
        students.add(new Student("Tran Thi Binh", 21));
        students.add(new Student("Le Hoang Cuong", 22));

        boolean result = dao.addStudents(students);
        if (result) {
            System.out.println("Thanh cong: Da them " + students.size() + " sinh vien vao bang students.");
        } else {
            System.out.println("That bai: Khong co sinh vien nao duoc luu.");
        }
    }

    private static void runUpdateStudent(Scanner scanner, StudentDAO dao) {
        int id = readPositiveInt(scanner, "Nhap ID sinh vien can cap nhat: ");
        String name = readNonEmptyName(scanner, "Nhap ten moi: ");
        int age = readPositiveInt(scanner, "Nhap tuoi moi: ");

        boolean updated = dao.updateStudent(id, name, age);
        if (updated) {
            System.out.println("Cap nhat sinh vien thanh cong!");
        } else {
            System.out.println("Cap nhat that bai!");
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            if (raw.isEmpty()) {
                System.out.println("Loi: Khong duoc de trong.");
                continue;
            }
            try {
                int value = Integer.parseInt(raw);
                if (value > 0) {
                    return value;
                }
                System.out.println("Loi: Gia tri phai lon hon 0.");
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so nguyen hop le.");
            }
        }
    }

    private static String readNonEmptyName(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Loi: Ten khong duoc de trong.");
                continue;
            }
            if (name.length() > 100) {
                System.out.println("Loi: Ten toi da 100 ky tu.");
                continue;
            }
            return name;
        }
    }

    private static void runDeleteStudentsByAge(Scanner scanner, StudentDAO dao) {
        int age = readPositiveInt(scanner, "Nhap nguong tuoi (xoa sinh vien co tuoi nho hon): ");
        int deletedRows = dao.deleteStudentsByAge(age);

        if (deletedRows >= 0) {
            System.out.println("Hoan tat: Da xoa " + deletedRows + " sinh vien co tuoi < " + age + ".");
        } else {
            System.out.println("Xoa that bai: Transaction da rollback, khong co sinh vien nao bi xoa.");
        }
    }
}