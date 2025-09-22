package M02laba02;

public class Main {
    public static void main(String[] args) {
        // === DRY ===
        OrderService os = new OrderService();
        os.createOrder("Удилище", 2, 150.0);
        os.updateOrder("Удилище", 3, 150.0);

        // DRY — общий базовый класс Vehicle
        Car car = new Car();
        Truck truck = new Truck();
        car.start(); car.stop();
        truck.start(); truck.stop();

        // === KISS ===
        Calculator calc = new Calculator();
        System.out.println("2 + 3 = " + calc.add(2, 3));
        System.out.println("5 - 1 = " + calc.sub(5, 1));


        System.out.println("Выполняю действие (KISS: без Singleton и Client)");

        // === YAGNI ===
        Area area = new Area();
        System.out.println("Площадь круга r=3: " + area.circle(3));
        System.out.println("Площадь квадрата a=4: " + area.square(4));

        MathOperations mo = new MathOperations();
        System.out.println("Сложение 10 и 20: " + mo.add(10, 20));
    }
}
