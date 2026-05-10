import java.util.ArrayList;

public class CartItems {
    private ArrayList <Goods> Goods3;
    private Goods goods;
    private int count;

    public ArrayList<Goods> getGoods3() {
        return Goods3;
    }

    public void setGoods3(ArrayList<Goods> goods3) {
        Goods3 = goods3;
    }

    public CartItems(ArrayList<Goods> goods3) {
        Goods3 = goods3;
    }

    public CartItems(Goods goods, int count) {
        this.goods = goods;
        this.count = count;
    }

    public CartItems(){
    }

    public Goods getGoods() {
        return goods;
    }

    public void setGoods(Goods goods) {
        this.goods = goods;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
}