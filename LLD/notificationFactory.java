package LLD;

import javax.management.Notification;

abstract class notificationFactory {

    protected abstract Notification createNotification();

    public void sendNotification(String msg){
        Notification notification = createNotification();
        notification.send(msg);
    }
    
}