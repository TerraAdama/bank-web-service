package ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebService(serviceName = "bankWs")
public class BankAccountService {

    @WebMethod(operationName = "conversionEuroToDh")
    public double conversion(@WebParam(name = "amount") double amount) {
        return amount * 10.75;
    }

    @WebMethod
    public Account getAccount(@WebParam(name = "code") int code){
        return new Account(code, 5200, new Date());
    }

    @WebMethod
    public List<Account> getAccounts(){
        return List.of(
                new Account(1, 4250, new Date()),
                new Account(2, 5400, new Date()),
                new Account(3, 15400, new Date())
        );
    }

}
