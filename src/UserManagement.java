import java.util.Scanner;

public class UserManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = "";
        String email = "";
        String phone = "";
        String password = "";

        boolean hasData = false;

        int choice;
        do {
            System.out.println("****************** QUẢN LÝ NGƯỜI DÙNG ******************");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.println("********************************************************");

            choice = HelperValid.validNumber(sc, "Lựa chọn của bạn: ");
            switch (choice) {
                case 1 -> {
                    System.out.println("---Nhập thông tin người dùng---");
                    name = HelperValid.validName(sc, "Nhập họ và tên: ");
                    email = HelperValid.validEmail(sc, "Nhập email: ");
                    phone = HelperValid.validPhone(sc, "Nhập số điện thoại: ");
                    password = HelperValid.validPassword(sc, "Nhập mật khẩu: ");

                    hasData = true;
                    System.out.println("Nhập thông tin thành công!");
                }
                case 2 -> {
                    if (!hasData) {
                        System.out.println("Chưa có dữ liệu! Vui lòng chọn 1 để nhập thông tin.");
                        break;
                    }

                    String cleanName = name.trim().replaceAll("\\s+", " ");
                    String[] words = cleanName.split(" ");
                    StringBuilder nameAfter = new StringBuilder();

                    for (String word : words) {
                        nameAfter.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1).toLowerCase()).append(" ");
                    }

                    name = nameAfter.toString().trim();
                    System.out.println("Tên sau khi chuẩn hóa là: " + name);

                }
                case 3 -> {
                    if (!hasData) {
                        System.out.println("Chưa có dữ liệu! Vui lòng chọn 1 để nhập thông tin.");
                        break;
                    }

                    String emailRegex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
                    boolean isValid = email.matches(emailRegex);
                    System.out.println("Email: " + email + (isValid ? " hợp lệ" : " không hợp lệ"));

                }
                case 4 -> {
                    if (!hasData) {
                        System.out.println("Chưa có dữ liệu! Vui lòng chọn 1 để nhập thông tin.");
                        break;
                    }

                    String regexPhone = "^(098|096|033|012)\\d{8}$";
                    boolean isValid = phone.matches(regexPhone);
                    System.out.println("Số điện thoại: " + phone + (isValid ? " hợp lệ" : " không hợp lệ"));
                }
                case 5 -> {
                    if (!hasData) {
                        System.out.println("Chưa có dữ liệu! Vui lòng chọn 1 để nhập thông tin.");
                        break;
                    }

                    String passRegex = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*]).{8,}$";
                    boolean isValid = passRegex.matches(passRegex);
                    System.out.println("Mật khẩu: " + password + (isValid ? " hợp lệ" : " không hợp lệ"));

                }
                case 6 -> {
                    System.out.println("Đã thoát chương trình");
                    System.exit(0);
                }

                default -> {
                    System.out.println("Hiện tại chương trình chỉ hỗ trợ 1-7");
                }
            }
        } while (true);
    }
}
