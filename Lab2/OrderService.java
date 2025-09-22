package M02laba02;

public class OrderService {

    private double calcTotal(int quantity, double price) {
        return quantity * price;
    }

    private void print(String action, String productName, double total) {
        System.out.println(action + " для \"" + productName + "\". Итого: " + total);
    }

    public void createOrder(String productName, int quantity, double price) {
        double totalPrice = calcTotal(quantity, price);
        print("Заказ создан", productName, totalPrice);
    }

    public void updateOrder(String productName, int quantity, double price) {
        double totalPrice = calcTotal(quantity, price);
        print("Заказ обновлён", productName, totalPrice);
    }
}
