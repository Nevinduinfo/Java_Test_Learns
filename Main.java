import java.util.List;
import java.util.ArrayList;

public class Main{
    public static void main(String[] args){
        List<Products> listProduct = new ArrayList<>();
        listProduct.add(new Products(101,"Laptop", 2000, true));
        listProduct.add(new Products(102,"Lapto", 22000, true));
        System.out.println(listProduct.get(0).getName());
        listProduct.remove(0);
        int p = listProduct.size();
        System.out.println(listProduct.get(0).getName());
        System.out.println(p);
    }
}
