import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        OrderManager manager = new OrderManager();

        while (true) {

            showMenu();

            int choice;

            try {

                System.out.print("Lựa chọn của bạn: ");

                choice = Integer.parseInt(scanner.nextLine());

            } catch (Exception e) {

                System.out.println("Vui lòng nhập số!");

                continue;
            }

            switch (choice) {

                case 1:
                    addOrder(manager);
                    break;

                case 2:
                    updateOrder(manager);
                    break;

                case 3:
                    deleteOrder(manager);
                    break;

                case 4:
                    manager.display();
                    break;

                case 5:
                    System.out.println("Thoát chương trình!");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    // Hiển thị menu
    public static void showMenu() {

        System.out.println("\n******** MENU QUẢN LÝ ĐƠN HÀNG ********");
        System.out.println("1. Thêm đơn hàng");
        System.out.println("2. Sửa đơn hàng");
        System.out.println("3. Xóa đơn hàng");
        System.out.println("4. Hiển thị danh sách đơn hàng");
        System.out.println("5. Thoát");
    }

    // Thêm đơn hàng
    public static void addOrder(OrderManager manager) {

        String orderCode;

        do {

            System.out.print("Nhập mã đơn hàng: ");

            orderCode = scanner.nextLine().trim();

            if (orderCode.isEmpty()) {

                System.out.println("Vui lòng không để trống!");
            }

        } while (orderCode.isEmpty());

        String customerName;

        do {

            System.out.print("Nhập tên khách hàng: ");

            customerName = scanner.nextLine().trim();

            if (customerName.isEmpty()) {

                System.out.println("Vui lòng không để trống!");
            }

        } while (customerName.isEmpty());

        Order order = new Order(orderCode, customerName);

        manager.add(order);
    }

    // Sửa đơn hàng
    public static void updateOrder(OrderManager manager) {

        manager.display();

        System.out.print("Nhập mã đơn hàng cần sửa: ");

        String code = scanner.nextLine();

        String newCustomerName;

        do {

            System.out.print("Nhập tên khách hàng mới: ");

            newCustomerName = scanner.nextLine().trim();

            if (newCustomerName.isEmpty()) {

                System.out.println("Vui lòng không để trống!");
            }

        } while (newCustomerName.isEmpty());

        Order order = new Order(code, newCustomerName);

        manager.update(code, order);
    }

    // Xóa đơn hàng
    public static void deleteOrder(OrderManager manager) {

        manager.display();

        System.out.print("Nhập mã đơn hàng cần xóa: ");

        String code = scanner.nextLine();

        manager.delete(code);
    }
}