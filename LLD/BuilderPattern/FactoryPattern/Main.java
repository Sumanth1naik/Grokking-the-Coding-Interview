package LLD.BuilderPattern.FactoryPattern;

public class Main {
    public static void main(String[] args) {
        NotificationFactory factory = new NotificationFactory();

        Notification email = factory.createNotification("email");

        Notification sms = factory.createNotification("sms");

        sms.notifyUser();

        Email obj = new Email();
        obj.notifyUser();
        email.notifyUser();
    }
}
