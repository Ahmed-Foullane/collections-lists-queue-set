package SetCollection;

public interface IBank {
    void addAccount(Account account);
    void displayAllAccounts();
    int getTotalAccounts();
    Account searchAccountByHolderName(String name);
    Boolean removeByAccountNumber(int accountNumber);
}
