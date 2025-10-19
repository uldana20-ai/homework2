package dry;

public class Main {
    public static void main(String[] args) {
        Logger logger = new Logger();

        logger.log("error", "File not found");
        logger.log("warning", "Low memory");
        logger.log("info", "Application started");
    }
}
