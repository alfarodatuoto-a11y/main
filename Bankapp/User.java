import java.util.ArrayList;
import java.util.Random;

public class User {
    public String username;
    public String password;
    public String accountNumber;
    public double balance;

    ArrayList<String> transactions = new ArrayList<>();
    ArrayList<String> history = new ArrayList<>();

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.accountNumber = "ACC" + (100000 + new Random().nextInt(900000));
        this.balance = 0;
    }
}
