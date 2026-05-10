import java.util.ArrayList;

public class Goods {
    private int code;
    private String name;
    private String date;
    private long price;
    private int stock;//The number of each of goods that left
    private static ArrayList<Goods> GoodList = new ArrayList<>();

    public Goods(int code, String name, String date, long price, int stock) {
        this.code = code;
        this.name = name;
        this.date = date;
        this.price = price;
        this.stock = stock;
    }
    public Goods(){
    }

    public static ArrayList<Goods> getGoodList() {
        return GoodList;
    }

    public static void setGoodList(ArrayList<Goods> goodList) {
        GoodList = goodList;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public long getPrice() {
        return price;
    }

    public void setPrice(long price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int number) {
        this.stock = stock;
    }

}
