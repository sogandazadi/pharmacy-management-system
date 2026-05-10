import java.time.LocalDateTime;
import java.util.ArrayList;

public class Buying {
    private String date;   //Date and time of purchase
    private ArrayList<CartItems> Cart;
    private User customer;

    public Buying(String date, ArrayList<CartItems> cart, User customer) {
        this.date = date;
        Cart = cart;
        this.customer = customer;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public ArrayList<CartItems> getCart() {
        return Cart;
    }

    public void setCart(ArrayList<CartItems> cart) {
        Cart = cart;
    }

    public User getCustomer() {
        return customer;
    }

    public void setCustomer(User customer) {
        this.customer = customer;
    }
}
