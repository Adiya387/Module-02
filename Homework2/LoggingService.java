package M02Homework02;

public class LoggingService {
    public void logToDatabase(String message) {
        String connectionString = AppConfig.CONNECTION_STRING;
        System.out.println("Лог в БД (" + connectionString + "): " + message);
    }
}
