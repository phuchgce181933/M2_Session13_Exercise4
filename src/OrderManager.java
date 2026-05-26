import java.util.ArrayList;

public class OrderManager implements Manage<Order> {

    private ArrayList<Order> orders = new ArrayList<>();

    @Override
    public void add(Order item) {

        orders.add(item);

        System.out.println("Đơn hàng đã được thêm thành công.");
    }

    @Override
    public void update(String code, Order item) {

        boolean isFound = false;

        for (Order order : orders) {

            if (order.getOrderCode().equalsIgnoreCase(code)) {

                order.setCustomerName(item.getCustomerName());

                isFound = true;

                break;
            }
        }

        if (isFound) {

            System.out.println("Đơn hàng đã được sửa thành công.");

        } else {

            System.out.println("Không tìm thấy đơn hàng!");
        }
    }

    @Override
    public void delete(String code) {

        Order foundOrder = null;

        for (Order order : orders) {

            if (order.getOrderCode().equalsIgnoreCase(code)) {

                foundOrder = order;

                break;
            }
        }

        if (foundOrder != null) {

            orders.remove(foundOrder);

            System.out.println("Đơn hàng đã được xóa thành công.");

        } else {

            System.out.println("Không tìm thấy đơn hàng!");
        }
    }

    @Override
    public void display() {

        if (orders.isEmpty()) {

            System.out.println("Danh sách đơn hàng trống!");

            return;
        }

        System.out.println("\nDanh sách đơn hàng:");

        int index = 1;

        for (Order order : orders) {

            System.out.println(index + ". " + order);

            index++;
        }
    }
}