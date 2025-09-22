package M02Homework02;

public class Logger {
    public enum Level { ERROR, WARNING, INFO }

    public void log(Level level, String message) {
        System.out.println(level.name() + ": " + message);
    }
}
