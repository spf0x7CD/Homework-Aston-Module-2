import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class FileManager {
    private StringBuilder fileContent;
    private String filePath;
    private final Scanner scanner;

    public FileManager(Scanner scanner) {
        this.scanner = scanner;
    }

    public FileManager setFilePath(String filePath) throws FileInteractionException {
        this.filePath = filePath;
        this.fileContent = new StringBuilder();
        readFile();
        return this;
    }

    public String getFilePath() {
        return filePath;
    }

    private void readFile() throws FileInteractionException {
        Path path = getPathByStr(filePath);
        String content;
        try {
            content = Files.readString(path);
        } catch (NoSuchFileException e) {
            throw new FileInteractionException("Некорректный путь к файлу", filePath, e);
        } catch (SecurityException e) {
            throw new FileInteractionException("Ошибка доступа к файлу", filePath, e);
        } catch (IOException e) {
            throw new FileInteractionException(filePath, e);
        }
        if (!fileContent.isEmpty()) {
            fileContent.replace(0, fileContent.length(), content);
        } else {
            fileContent.append(content);
        }
    }

    private void writeToFile(String content) throws FileInteractionException {
        Path path = getPathByStr(filePath);
        try {
            Files.writeString(path, fileContent + content);
            fileContent.append(content);
        } catch (NoSuchFileException e) {
            throw new FileInteractionException("Некорректный путь к файлу", filePath, e);
        } catch (SecurityException e) {
            throw new FileInteractionException("Ошибка доступа к файлу", filePath, e);
        } catch (IOException e) {
            throw new FileInteractionException(filePath, e);
        }
    }

    private Path getPathByStr(String filePath) {
        return Paths.get(filePath);
    }

    public FileManager writeFileFromCommandLine() throws FileInteractionException {
        String content = scanner.nextLine();
        writeToFile(content);
        return this;
    }

    @Override
    public String toString() {
        return fileContent.toString();
    }
}
