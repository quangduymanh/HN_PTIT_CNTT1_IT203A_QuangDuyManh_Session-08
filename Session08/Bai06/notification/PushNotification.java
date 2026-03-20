package Session08.Bai06.notification;

public class PushNotification implements NotificationService {
    public void notifyUser(String message) {
        System.out.println("Gui push notification: " + message);
    }
}