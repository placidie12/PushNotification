public class Main {
    public static void main(String[] args) {

        NotificationService emailService = new EmailNotification();
        emailService.sendNotification("Hello via Email!");


        NotificationService smsService = new SMSNotification();
        smsService.sendNotification("Hello via SMS!");


        PushNotification push = new PushNotification("Device123");
        NotificationService pushService = push;
        pushService.sendNotification("Hello via Push!");
        pushService.setDefaultPriority("High");


    }
}