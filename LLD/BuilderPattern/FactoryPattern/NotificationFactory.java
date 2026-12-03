package LLD.BuilderPattern.FactoryPattern;

public class NotificationFactory {
    public Notification createNotification(String channel){

        switch (channel.toUpperCase()) {
            case "EMAIL":
                return new Email();
            case "SMS":
                return new SMS();                
                
            case "PUSH":
                return new PushNotification();
        
            default:
                throw new IllegalArgumentException(channel);
        }
    }

    
}
