public class PushNotification implements NotificationService {
    private String deviceId;
    private String priority;


    public PushNotification(String deviceId) {
        this.deviceId = deviceId;
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("Sending Push Notification to device " + deviceId + ": " + message);
    }


    @Override
    public void setDefaultPriority(String priority) {
        this.priority = priority;
        System.out.println("Push Notification default priority set to: " + priority);
    }
}