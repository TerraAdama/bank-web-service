package ws;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BankAccountService {

    public double conversion(double amount) {
        return amount * 10.75;
    }

    public Account getAccount(int code){
        return new Account(code, 5200, new Date());
    }

    public List<Account> getAccounts(){
        return List.of(
                new Account(1, 4250, new Date()),
                new Account(2, 5400, new Date()),
                new Account(3, 15400, new Date())
        );
    }

}
