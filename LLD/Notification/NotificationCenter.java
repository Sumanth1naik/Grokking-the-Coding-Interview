package LLD.Notification;
// Define an abstract Alert class that stores the target and declares
// channel() and render().
//
// Implement EmailAlert, SmsAlert, and PushAlert as subclasses.
// NotificationCenter is provided. Do not modify it.

import java.util.*;

abstract class Alert{
    public abstract String channel();
    public abstract String render(String message);

}
class EmailAlert extends Alert{
    private String channel;
    EmailAlert(String channel){
        this.channel = channel;
    }
    @Override
    public String channel() {
        return "email";
    }
    @Override
    public String render(String message) {

        return "EMAIL to "+channel+": "+message;
    }
}
class SmsAlert extends Alert{
    private String channel;
    SmsAlert(String channel){
        this.channel = channel;
    }
    @Override
    public String channel() {
        return "sms";
    }
    @Override
    public String render(String message) {
        if(message.length()>20){
           message =  message.substring(0,20);
        }
        return "SMS to "+channel+": "+message;
    }
}
class PushAlert extends Alert{
    private String channel;
    PushAlert(String channel){
        this.channel = channel;
    }
    @Override
    public String channel() {
        return "push";
    }
    @Override
    public String render(String message) {
        return "PUSH to "+channel+": "+message.toUpperCase();
    }
}
class NotificationCenter {
    private final List<Alert> channels = new ArrayList<>();

    public NotificationCenter() {
    }

    private Alert channelAt(int index) {
        if (index < 0 || index >= channels.size()) {
            return null;
        }
        return channels.get(index);
    }

    public int addEmail(String to) {
        channels.add(new EmailAlert(to));
        return channels.size() - 1;
    }

    public int addSms(String phone) {
        channels.add(new SmsAlert(phone));
        return channels.size() - 1;
    }

    public int addPush(String device) {
        channels.add(new PushAlert(device));
        return channels.size() - 1;
    }

    public int count() {
        return channels.size();
    }

    public String channelOf(int index) {
        Alert channel = channelAt(index);
        return channel == null ? "UNKNOWN" : channel.channel();
    }

    public String send(int index, String message) {
        Alert channel = channelAt(index);
        return channel == null ? "UNKNOWN" : channel.render(message);
    }

    public String[] sendAll(String message) {
        String[] results = new String[channels.size()];
        for (int i = 0; i < channels.size(); i++) {
            results[i] = channels.get(i).render(message);
        }
        return results;
    }

    public static void main(String[] args) {
        NotificationCenter obj = new NotificationCenter();
        System.out.println(obj.addEmail("alice@mail.com"));
        System.out.println(obj.addSms("9876543210"));
        System.out.println(obj.send(0, "Your order has shipped"));
        System.out.println(obj.send(1, "Your order has shipped"));
        System.out.println(obj.count());
    }
}