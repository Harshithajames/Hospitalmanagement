import models.DBConnection;

public class TestConnection {
    public static void main(String[] args) {
        if (DBConnection.getConnection() != null) {
            System.out.println("Connection OK");
        } else {
            System.out.println("Failed");
        }
    }
}
