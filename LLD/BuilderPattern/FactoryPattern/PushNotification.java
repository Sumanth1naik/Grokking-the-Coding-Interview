package LLD.BuilderPattern.FactoryPattern;

public class PushNotification implements Notification{

    @Override
    public void notifyUser() {
     System.out.println("Sending the Push Notification");
    }
}
