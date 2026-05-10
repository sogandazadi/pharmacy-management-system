import java.util.ArrayList;

public class User {
    private Role role;
    private String username;
    private String password;
    private String name;
    private String lastname;
    private String phoneNumber;
    private BankAccount BankAccount;
    private ArrayList<CartItems> Cart;

    public void setCart(ArrayList<CartItems> cart) {
        Cart = cart;
    }

    public User(Role role, String username, String password, String name, String lastname, String phoneNumber) {
        this.role = role;
        this.username = username;
        this.password = password;
        this.name = name;
        this.lastname = lastname;
        this.phoneNumber = phoneNumber;
        this.BankAccount = new BankAccount(0);
        this.Cart = new ArrayList<>();
    }
    public User(){

    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role rl) {
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public ArrayList<CartItems> getCart() {
        return Cart;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public BankAccount getBankAccount() {
        return BankAccount;
    }

    public void setBankAccountA(BankAccount BankAccountA) {
        this.BankAccount = BankAccountA;
    }

}

