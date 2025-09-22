package M02Homework02;

public class Main {
    public static void main(String[] args) {
        // === DRY ===
        Logger logger = new Logger();
        logger.log(Logger.Level.ERROR, "Ошибка подключения");
        logger.log(Logger.Level.WARNING, "Низкое пространство на диске");
        logger.log(Logger.Level.INFO, "Система запущена");

        DatabaseService db = new DatabaseService();
        db.connect();
        new LoggingService().logToDatabase("Запуск приложения");

        // === KISS ===
        NumberProcessor np = new NumberProcessor();
        int[] nums = { -2, 0, 1, 4, 7 };
        System.out.println("processNumbers:");
        np.processNumbers(nums);
        System.out.println("printPositiveNumbers:");
        np.printPositiveNumbers(nums);
        System.out.println("divide 10/0 -> " + np.divide(10, 0));
        System.out.println("divide 10/2 -> " + np.divide(10, 2));

        // === YAGNI ===
        SimpleUser u = new SimpleUser("Айжан", "aijan@example.com", "Алматы");
        System.out.println("Пользователь: " + u.name + ", " + u.email + ", " + u.address);

        ReportGenerator rg = new ReportGenerator();
        rg.generatePdfReport();
    }
}
