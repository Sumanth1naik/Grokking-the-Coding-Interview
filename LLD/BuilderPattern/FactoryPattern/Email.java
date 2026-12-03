package LLD.BuilderPattern.FactoryPattern;

public class Email implements Notification{

    @Override 
    public void notifyUser(){
        System.out.println("Sending the Email notification");
    }
    
}
