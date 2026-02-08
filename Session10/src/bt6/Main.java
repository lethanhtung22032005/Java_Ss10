package bt6;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Product> list = new ArrayList<>();
        list.add(new Product("Laptop", 2000));
        list.add(new Product("Mouse", 25));
        list.add(new Product("Keyboard", 70));
        list.add(new Product("Monitor", 300));

        List<Product> byPrice = new ArrayList<>(list);
        Collections.sort(byPrice, new Comparator<Product>() {
            @Override
            public int compare(Product a, Product b) {
                return Double.compare(a.getPrice(), b.getPrice());
            }
        });

        System.out.println("Sap xep theo gia tang dan (Anonymous Class):");
        byPrice.forEach(System.out::println);

        List<Product> byName = new ArrayList<>(list);
        byName.sort((a, b) -> a.getName().compareTo(b.getName()));

        System.out.println("\nSap xep theo ten A-Z (Lambda):");
        byName.forEach(System.out::println);
    }
}
