package LLD.BuilderPattern.FactoryPattern;

public class SMS implements Notification{

    @Override
    public void notifyUser() {
        System.out.println("Sending the SMS notification");    
    }
    
}
