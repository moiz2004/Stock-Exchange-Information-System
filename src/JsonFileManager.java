import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;

public class JsonFileManager {
    public static void saveJson(String fileName, String json) throws Exception {
        Path dir = Paths.get("C:\\Users\\USER\\OneDrive\\Documents\\NetBeansProjects\\Stock_Exchange\\src\\Market_Data");
        if (!Files.exists(dir)) Files.createDirectories(dir);
        Files.write(dir.resolve(fileName), json.getBytes());
    }

    public static String readJson(String fileName) throws Exception {
        Path p = Paths.get("C:\\Users\\USER\\OneDrive\\Documents\\NetBeansProjects\\Stock_Exchange\\src\\Market_Data").resolve(fileName);
        if (!Files.exists(p)) return null;
        return new String(Files.readAllBytes(p));
    }
}