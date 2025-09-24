package SetCollection;

import java.util.HashSet;
import java.util.Set;

public class Bank implements IBank {
    private Set<Account> accounts = new HashSet<>();


    @Override
    public void addAccount(Account account) {
        accounts.add(account);

    }

    @Override
    public void displayAllAccounts() {
        for (Account a: accounts){
            System.out.println(a);
        }

    }

    @Override
    public int getTotalAccounts() {
        return accounts.size();
    }

    @Override
    public Account searchAccountByHolderName(String name) {
        for (Account a: accounts){
            if (a.getHolderName().equals(name)){
                return a;
            }
        }
        return null;
    }

    @Override
    public Boolean removeByAccountNumber(int accountNumber) {
        for (Account a: accounts){
            if (a.getAccountNumber() == accountNumber){
                accounts.remove(a);
                return true;
            }
        }
        return  false;
    }
}
