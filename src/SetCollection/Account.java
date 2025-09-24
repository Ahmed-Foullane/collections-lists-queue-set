package SetCollection;

public class Account {
    private int AccountNumber;
    private double Balance;
    private String holderName;

    public Account(int accountNumber, double balance, String holderName) {
        AccountNumber = accountNumber;
        Balance = balance;
        this.holderName = holderName;
    }

    public int getAccountNumber() {
        return AccountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        AccountNumber = accountNumber;
    }

    public double getBalance() {
        return Balance;
    }

    public void setBalance(double balance) {
        Balance = balance;
    }

    public String getHolderName() {
        return holderName;
    }

    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    @Override
    public String toString() {
        return "Account{" +
                "AccountNumber=" + AccountNumber +
                ", Balance=" + Balance +
                ", holderName='" + holderName + '\'' +
                '}';
    }
}
