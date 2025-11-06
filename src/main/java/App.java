import java.nio.file.Paths;
import java.util.Scanner;

public class App {

    public static void main(String[] args) throws FileInteractionException {
        Scanner scanner = new Scanner(System.in);
        FileManager fileManager = new FileManager(scanner);
        while (true) {
            System.out.print("Введите абсолютный путь к файлу: ");
            String path = getPathFromCommandLine(scanner);
            if (Paths.get(path).isAbsolute()) {
                fileManager.setFilePath(path);
            } else {
                System.out.println("Неправильный путь к файлу.");
                continue;
            }
            inner:
            while (true) {
                System.out.print("Чтение/запись или назад (r/w or b)?: ");
                String answer = scanner.nextLine();
                switch (answer) {
                    case "r":
                        System.out.println(fileManager);
                        break;
                    case "w":
                        fileManager.writeFileFromCommandLine();
                        System.out.println(fileManager);
                        break;
                    case "b":
                        break inner;
                    default:
                        System.out.println("Неправильная команда.");
                }
            }
        }
    }

    private static void enterFilePathBlock(FileManager fileManager, Scanner scanner) {
        try {
            System.out.print("Введите абсолютный путь к файлу: ");
            fileManager.setFilePath(getPathFromCommandLine(scanner));
        } catch (FileInteractionException e) {
            System.out.println(e.getMessage());
        }
    }

    private static String getPathFromCommandLine(Scanner scanner) {
        return scanner.nextLine();
    }

}
