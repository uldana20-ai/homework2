package dry;

public class DatabaseService {
    public void connect() {
        System.out.println("Connecting to: " + Config.CONNECTION_STRING);
    }
}
