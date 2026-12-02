import java.util.List;
import java.util.ArrayList;

public class Main{
    public static void main(String[] args){
        List<Products> listProducts = new ArrayList<>();
        listProducts.add(new Products(101,"Laptioi", 10111, true));

        System.out.println(listProducts.get(0).getName());
    }
}
