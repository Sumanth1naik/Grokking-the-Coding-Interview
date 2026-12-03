class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;
    public BankAccount(String accountNumber, String ownerName) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance  = 0.00;
    }
    
    public boolean deposit(double amount) {
        if(amount>0){
        balance +=amount;
        return true;
        }
        return false;
    }
    
    public boolean withdraw(double amount) {
        if(amount > 0 && amount<=balance){
            balance-=amount;
            return true;
        }
        return false;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public String getSummary() {
        return ownerName+" ("+accountNumber+") | Balance: $"+String.format("%.2f", balance);
    }
}
