package homeWork;

public class Account {

    private String accountNumber;

    private String ownerName;

    private double balance;


    public String getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(String accountNumber) {
        if(accountNumber==null){
            System.out.println("Account number cannot be null");
        }else if(accountNumber.isEmpty()){
            System.out.println("Account Number is Empty");
        }
        else if
            (accountNumber.length()>=4) {
            System.out.println("accountNumber: "+accountNumber);
            return;
        }
        this.accountNumber = accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        if (ownerName.length()>=3) {
            System.out.println("ownerName:" + ownerName);
        }else if (ownerName.isEmpty()){
            System.out.println("OwnerName  is Empty");

        }
        this.ownerName = ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if( balance>0 ){
            System.out.println("Balance:"+balance);
        }else if (balance<0){
            throw new RuntimeException("Balance cannot be negative");
        }
        this.balance = balance;
    }

    public Account(String accountNumber, String ownerName, double balance) {
        setAccountNumber(accountNumber);
        setOwnerName(ownerName);
        setBalance(balance);
    }

    public void depositAccount(double amount){
        if(amount>0){
            setBalance(getBalance()+amount);
        }else if (amount<0){
            System.out.println("Invalid amount");
        }

    }


    public void withdrawAccount(double amount){
        if(amount<=0){
            System.out.println("Invalid amount");
            return;
        }
        if (balance>=amount){
            balance-=amount;
            System.out.println("Withdraw successful! New balance: " + balance);
        }else{
            System.out.println("Not enough balance");
        }


    }

    @Override
    public String toString() {
        return "Account{" +
                "accountNumber='" + accountNumber + '\'' +
                ", ownerName='" + ownerName + '\'' +
                ", balance=" + balance +
                '}';
    }
}
