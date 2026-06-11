import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    private static LinkedList<Person> userList = new LinkedList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = getValidChoice();

            switch (choice) {
                case 1:
                    addUser();
                    break;
                case 2:
                    deleteUser();
                    break;
                case 3:
                    displayUsers();
                    break;
                case 4:
                    System.out.println("Cảm ơn bạn đã sử dụng chương trình!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n************** MENU QUẢN LÝ NGƯỜI DÙNG **************");
        System.out.println("1. Thêm người dùng");
        System.out.println("2. Xóa người dùng");
        System.out.println("3. Hiển thị danh sách người dùng");
        System.out.println("4. Thoát");
        System.out.print("Lựa chọn của bạn: ");
    }

    private static int getValidChoice() {
        while (true) {
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice >= 1 && choice <= 4) {
                    return choice;
                } else {
                    System.out.print("Vui lòng chọn số từ 1 đến 4: ");
                }
            } catch (Exception e) {
                System.out.print("Vui lòng nhập số: ");
            }
        }
    }

    private static void addUser() {
        System.out.println("\n--- THÊM NGƯỜI DÙNG ---");

        String name = getNonEmptyInput("Nhập tên người dùng: ");
        String email = getNonEmptyInput("Nhập email người dùng: ");
        String phone = getNonEmptyInput("Nhập số điện thoại người dùng: ");

        Person newPerson = new Person(name, email, phone);
        userList.add(newPerson);

        System.out.println("Người dùng đã được thêm thành công.");
    }

    private static void deleteUser() {
        if (userList.isEmpty()) {
            System.out.println("Danh sách trống! Không có người dùng để xóa.");
            return;
        }

        System.out.print("\nNhập email người dùng để xóa: ");
        String email = scanner.nextLine().trim();

        boolean removed = false;
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getEmail().equalsIgnoreCase(email)) {
                System.out.println("Đã xóa: " + userList.get(i).getName());
                userList.remove(i);
                removed = true;
                break;
            }
        }

        if (!removed) {
            System.out.println("Không tìm thấy người dùng có email: " + email);
        }
    }

    private static void displayUsers() {
        System.out.println("\nDanh sách người dùng:");
        if (userList.isEmpty()) {
            System.out.println("Chưa có người dùng nào trong danh sách.");
            return;
        }

        for (Person p : userList) {
            System.out.println(p);
        }
    }

    private static String getNonEmptyInput(String message) {
        String input;
        while (true) {
            System.out.print(message);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Vui lòng không để trống !");
        }
    }
}