package M02Homework02;

import java.nio.file.Files;
import java.nio.file.Path;

public class FileReader {
    public String readFile(String filePath) {
        try {
            return Files.readString(Path.of(filePath));
        } catch (Exception e) {
            return "";
        }
    }
}
