public class Main {
    public static void main(String[] args) {
        System.out.println("=== Notification Management System ===");

        // Singleton demo
        ConfigurationManager config = ConfigurationManager.getInstance();
        System.out.println("App name: " + config.getAppName());

        // Singleton identity test
        ConfigurationManager config2 = ConfigurationManager.getInstance();
        System.out.println("Same instance? " + (config == config2));

        // Observer demo
        NotificationService svc = NotificationService.getInstance();
        svc.subscribe(new EmailNotifier());
        svc.subscribe(new SMSNotifier());
        svc.dispatch("Order #1042 confirmed.");

        // Factory demo
        Notification n = NotificationFactory.create("EMAIL");
        n.send("Your password has been reset.");

        Notification n2 = NotificationFactory.create("SMS");
        n2.send("Your OTP is 847201");
    }
}