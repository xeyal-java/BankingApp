package homeWork;

public class MortgageAccount extends Account {
    public MortgageAccount(String accountNumber, String ownerName, double balance) {
        super(accountNumber, ownerName, balance);
    }

    public void addMonthlyFee() {

        double newBalance =  getBalance()-10;
        setBalance(newBalance);

        if (newBalance < 0) {
            System.out.println("Warning: Negative balance!");

        }
    }
}
