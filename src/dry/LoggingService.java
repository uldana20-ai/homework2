package dry;

public class LoggingService {
    public void log(String message) {
        System.out.println("Logging to DB [" + Config.CONNECTION_STRING + "]: " + message);
    }
}
