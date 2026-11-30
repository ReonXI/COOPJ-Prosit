package product;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ProductMain {
    public static void main(String[] args) {
        Management management = new ProductManagement();

        List<Product> products = new ArrayList<>();
        products.add(new Product(3, "Clavier", 45.0));
        products.add(new Product(1, "Souris", 25.0));
        products.add(new Product(2, "Ecran", 450.0));

        // Consumer : afficher tous les produits.
        System.out.println("1. Tous les produits :");
        management.displayProducts(products, System.out::println);

        // Predicate + Consumer : filtrer et afficher les produits chers.
        System.out.println("\n2. Produits avec un prix >= 40 :");
        management.displayProductsByFilter(products,
                p -> p.getPrix() >= 40,
                System.out::println);

        // Function : extraire les noms sous forme de String.
        System.out.println("\n3. Noms des produits :");
        System.out.println(management.returnProductsNames(products, Product::getNom));

        // Supplier : creer un produit a partir d'une expression lambda.
        System.out.println("\n4. Creation d'un produit :");
        Product nouveau = management.createProduct(() -> new Product(4, "Casque", 75.0));
        products.add(nouveau);
        System.out.println(nouveau);

        // Comparator : trier par identifiant croissant.
        System.out.println("\n5. Produits tries par id :");
        management.sortProductsById(products, Comparator.comparingInt(Product::getId));
        management.displayProducts(products, System.out::println);

        // Stream : convertir la liste en Stream<Product>.
        System.out.println("\n6. Stream des produits :");
        management.convertToStream(products).forEach(System.out::println);
    }
}
