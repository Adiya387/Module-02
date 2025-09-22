package M02laba02;

public class Vehicle {
    private final String title;

    public Vehicle(String title) {
        this.title = title;
    }

    public void start() {
        System.out.println(title + " запускается");
    }

    public void stop() {
        System.out.println(title + " останавливается");
    }
}
