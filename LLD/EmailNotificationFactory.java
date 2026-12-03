package LLD;

import javax.management.Notification;

public class EmailNotificationFactory extends notificationFactory{

    @Override
    protected Notification createNotification() {
        var email = new EmailNotification(sender);
        email.
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'createNotification'");
    }
    
}
