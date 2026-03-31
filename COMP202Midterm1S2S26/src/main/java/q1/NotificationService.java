package q1;

import q3.SMSService;

import javax.management.Notification;

public class NotificationService {

    private static NotificationService instance;

    private NotificationService() {

    }

    public static NotificationService getInstance() {
        // TODO:

        // Ensure only one instance is created
       return null;
    }

    public void sendNotification(Notifier notifier, String message) {
        notifier.send(message);
    }
}
