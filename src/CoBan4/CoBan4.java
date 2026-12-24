package CoBan4;

import java.math.BigDecimal;
import java.util.Scanner;

public class CoBan4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AccountDAO dao = new AccountDAO();

        int fromId = readPositiveInt(scanner, "Nhap ID tai khoan nguon: ");
        int toId = readPositiveInt(scanner, "Nhap ID tai khoan dich: ");
        BigDecimal amount = readPositiveAmount(scanner, "Nhap so tien chuyen: ");

        boolean success = dao.transferFunds(fromId, toId, amount);
        if (success) {
            System.out.println("Thanh cong: Da chuyen " + amount + " tu TK " + fromId + " sang TK " + toId + ".");
        } else {
            System.out.println("That bai: Giao dich da bi huy (rollback).");
        }

        scanner.close();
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
                System.out.println("Loi: ID phai lon hon 0.");
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so nguyen hop le.");
            }
        }
    }

    private static BigDecimal readPositiveAmount(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            if (raw.isEmpty()) {
                System.out.println("Loi: So tien khong duoc de trong.");
                continue;
            }
            try {
                BigDecimal amount = new BigDecimal(raw);
                if (amount.compareTo(BigDecimal.ZERO) > 0) {
                    return amount;
                }
                System.out.println("Loi: So tien phai lon hon 0.");
            } catch (NumberFormatException e) {
                System.out.println("Loi: Vui long nhap so hop le (vi du: 150.50).");
            }
        }
    }
}