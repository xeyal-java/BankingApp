package homeWork;

public class LoanAccount extends Account {

    public LoanAccount(String accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }

    public void chargeInterest(){
        double newBalance =(getBalance() * 1.05);
        setBalance(newBalance);


    }
}
