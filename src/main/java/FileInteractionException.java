public class FileInteractionException extends Exception{
    private final String filePath;

    public FileInteractionException(String filePath, Throwable cause) {
        this("Ошибка чтения/записи из файла", filePath, cause);
    }

    public FileInteractionException(String message, String filePath) {
        super(message);
        this.filePath = filePath;
    }

    public FileInteractionException(String message, String filePath, Throwable cause) {
        super(message, cause);
        this.filePath = filePath;
    }

    @Override
    public String getMessage() {
        return super.getMessage() + " [Путь: " + filePath + "]";
    }

}

