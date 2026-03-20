package Session08.Bai06.notification;

public class PrintReceipt implements NotificationService {
    public void notifyUser(String message) {
        System.out.println("In hoa don: " + message);
    }
}