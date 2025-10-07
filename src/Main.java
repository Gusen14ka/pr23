class Logger {

    // Лог с одним сообщением
    public void log(String message) {
        System.out.println("[INFO] " + message);
    }

    // Лог с форматированием
    public void log(String format, Object... args) {
        String formatted = String.format(format, args);
        System.out.println("[INFO] " + formatted);
    }

    // Лог с уровнем
    public void log(LogLevel level, String format, Object... args) {
        String formatted = String.format(format, args);
        System.out.println("[" + level + "] " + formatted);
    }

}

enum LogLevel {
    INFO,
    WARNING,
    ERROR
}

public class Main {
      public static void main(String[] args) {
        Logger logger = new Logger();

        logger.log("Программа запущена");  
        // → [INFO] Программа запущена

        logger.log("Пользователь %s вошёл в систему", "admin");  
        // → [INFO] Пользователь admin вошёл в систему

        logger.log(LogLevel.WARNING, "Низкий уровень памяти: %d МБ", 128);  
        // → [WARNING] Низкий уровень памяти: 128 МБ
    }
}