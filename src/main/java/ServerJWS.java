import jakarta.xml.ws.Endpoint;
import ws.BankAccountService;

public class ServerJWS {

    public static void main(String[] args)  {
        String url = "http://0.0.0.0:8989/";
        Endpoint.publish(url, new BankAccountService());
        System.out.println("Server started on http://0.0.0.0:8989");
    }
}
