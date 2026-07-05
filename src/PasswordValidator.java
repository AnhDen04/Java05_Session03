import java.util.Scanner;

public class PasswordValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Khai báo
        String passwordRegex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$!%]).{8,}$";

        // 2. Nhập dữ liệu
        System.out.print("Nhập mật khẩu cần kiểm tra: ");
        String inputPassword = scanner.nextLine().trim();

        // 3. Xử lý
        boolean isValidPassword = inputPassword.matches(passwordRegex);

        // 4. In kết quả
        if (isValidPassword) {
            System.out.println("Mật khẩu hợp lệ");
        } else {
            System.out.println("Mật khẩu không hợp lệ");
        }

        scanner.close();
    }
}