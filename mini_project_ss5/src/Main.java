import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {

    public static String[] studentIds = new String[100];
    public static int count = 0;

    public static final String MSSV_REGEX = "^B\\d{7}$";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("""
                    ===== MENU QUẢN LÝ MSSV =====
                    1. Hiển thị danh sách MSSV
                    2. Thêm mới MSSV
                    3. Cập nhật MSSV
                    4. Xóa MSSV
                    5. Tìm kiếm MSSV
                    6. Thoát
                    ==============================
                    """);
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 : display(); break;
                case 2 : add(sc); break;
                case 3 : update(sc); break;
                case 4 : delete(sc); break;
                case 5 : search(sc); break;
                case 6 : System.out.println("Thoát chương trình..."); break;
                default : System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 6);
    }


    public static void display() {
        if (count == 0) {
            System.out.println("Danh sách MSSV rỗng!");
            return;
        }
        System.out.println("Danh sách MSSV:");
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + studentIds[i]);
        }
    }

    public static void add(Scanner sc) {
        if (count >= 100) {
            System.out.println("Danh sách đã đầy, không thể thêm mới!");
            return;
        }
        String newId;
        do {
            System.out.print("Nhập MSSV mới: ");
            newId = sc.nextLine();
            if (!Pattern.matches(MSSV_REGEX, newId)) {
                System.out.println("Sai định dạng! MSSV phải bắt đầu bằng B và theo sau là 7 chữ số.");
            }
        } while (!Pattern.matches(MSSV_REGEX, newId));

        studentIds[count++] = newId;
        System.out.println("Thêm MSSV thành công!");
    }

    public static void update(Scanner sc) {
        System.out.print("Nhập vị trí (index) cần sửa (1-" + count + "): ");
        int index = Integer.parseInt(sc.nextLine()) - 1;

        if (index < 0 || index >= count) {
            System.out.println("Index không hợp lệ!");
            return;
        }

        String newId;
        do {
            System.out.print("Nhập MSSV mới: ");
            newId = sc.nextLine();
            if (!Pattern.matches(MSSV_REGEX, newId)) {
                System.out.println("Sai định dạng MSSV!");
            }
        } while (!Pattern.matches(MSSV_REGEX, newId));

        studentIds[index] = newId;
        System.out.println("Cập nhật MSSV thành công!");
    }

    public static void delete(Scanner sc) {
        System.out.print("Nhập MSSV cần xóa: ");
        String id = sc.nextLine();
        int pos = -1;

        for (int i = 0; i < count; i++) {
            if (studentIds[i].equalsIgnoreCase(id)) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            System.out.println("Không tìm thấy MSSV!");
            return;
        }

        for (int i = pos; i < count - 1; i++) {
            studentIds[i] = studentIds[i + 1];
        }
        count--;
        System.out.println("Xóa MSSV thành công!");
    }

    public static void search(Scanner sc) {
        System.out.print("Nhập chuỗi cần tìm: ");
        String keyword = sc.nextLine().toLowerCase();

        boolean found = false;
        for (int i = 0; i < count; i++) {
            if (studentIds[i].toLowerCase().contains(keyword)) {
                System.out.println((i + 1) + ". " + studentIds[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy MSSV nào chứa \"" + keyword + "\"");
        }
    }
}
