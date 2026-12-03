package LLD.PaymentGateway;
import java.util.*;

abstract class Payment{
    private final String reference;
    private final String method;
    protected  final double amount;

    Payment(String reference,String method,double amount){
        this.reference = reference;
        this.method = method;
        this.amount = amount;
    }
    public abstract double fee();
    public double settlement(){
        return amount-fee();
    }
    public String receipt(){
        return String.format("%s, (%s): charged $%.2f, fee $%.2f, settled $%.2f", reference,method,amount,fee(),settlement());
        
    }
}

class CardPayment extends Payment{
    private final double RATE = 0.02;
    CardPayment(String reference, double amount){
        super(reference, "Card", amount);
    }

    @Override
    public double fee() {
        double feePercentage = (amount*RATE);
        return feePercentage;
    }
}

class WalletPayment extends Payment{
    private final double RATE = 0.01;
    WalletPayment(String reference, double amount){
        super(reference, "Wallet", amount);
    }
    @Override
    public double fee() {
        double feePercentage = amount*RATE;
        if(feePercentage>10){
            return 10;
        }
        return feePercentage;
    }
}

class UpiPayment extends Payment{
    UpiPayment(String reference, double amount){
        super(reference, "UPI", amount);
    }
    @Override
    public double fee() {
        return 0;
    }
}
class PaymentGateway {
    private final List<Payment> payments = new ArrayList<>();

    public PaymentGateway() {
    }

    public int addCard(String reference, double amount) {
        payments.add(new CardPayment(reference, amount));
        return payments.size() - 1;
    }

    public int addUpi(String reference, double amount) {
        payments.add(new UpiPayment(reference, amount));
        return payments.size() - 1;
    }

    public int addWallet(String reference, double amount) {
        payments.add(new WalletPayment(reference, amount));
        return payments.size() - 1;
    }

    public double fee(int index) {
        return payments.get(index).fee();
    }

    public double settlement(int index) {
        return payments.get(index).settlement();
    }

    public String receipt(int index) {
        return payments.get(index).receipt();
    }

    public double totalFees() {
        double total = 0;
        for (Payment payment : payments) {
            total += payment.fee();
        }
        return total;
    }

    public static void main(String[] args) {
        PaymentGateway obj = new PaymentGateway();
        // System.out.println(obj.addCard("ORD-1", 1000));
        // System.out.println(obj.addUpi("ORD-2", 500));
        // System.out.println(obj.receipt(0));
        // System.out.println(obj.receipt(1));
        // System.out.println(obj.totalFees());
         System.out.println(obj.addWallet("ORD-3", 2000));
        System.out.println(obj.fee(0));
        System.out.println(obj.settlement(0));
        System.out.println(obj.totalFees());
    }
}

/**
 * Your PaymentGateway object will be instantiated and called as such:
 * PaymentGateway obj = new PaymentGateway();
 * int param_1 = obj.addCard(reference, amount);
 * int param_2 = obj.addUpi(reference, amount);
 * int param_3 = obj.addWallet(reference, amount);
 * double param_4 = obj.fee(index);
 * double param_5 = obj.settlement(index);
 * String param_6 = obj.receipt(index);
 * double param_7 = obj.totalFees();
 */
