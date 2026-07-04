import java.util.Scanner;

public class HelperValid {
    public static int validNumber(Scanner sc, String mess) {
        while (true) {
            System.out.print(mess);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Vui lòng nhập số nguyên!");
            }
        }
    }

    public static String validName(Scanner sc, String mess) {
        while (true) {
            System.out.print(mess);
            String name = sc.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Tên không được để trống!");
            } else return name;

        }
    }

    public static String validEmail(Scanner sc, String mess) {
        while (true) {
            System.out.print(mess);
            String email = sc.nextLine().trim();
            if (email.isEmpty()) {
                System.out.println("Email không được để trống!");
            } else return email;

        }
    }

    public static String validPhone(Scanner sc, String mess) {
        while (true) {
            System.out.print(mess);
            String phone = sc.nextLine().trim();
            if (phone.isEmpty()) {
                System.out.println("Số điện thoại không được để trống!");
            } else return phone;

        }
    }

    public static String validPassword(Scanner sc, String mess) {
        while (true) {
            System.out.print(mess);
            String pass = sc.nextLine().trim();
            if (pass.isEmpty()) {
                System.out.println("Mật khẩu không được để trống!");
            } else return pass;

        }
    }


}
