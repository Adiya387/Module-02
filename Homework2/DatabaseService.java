package M02Homework02;

public class DatabaseService {
    public void connect() {
        String connectionString = AppConfig.CONNECTION_STRING;
        System.out.println("Подключение к БД: " + connectionString);
    }
}
