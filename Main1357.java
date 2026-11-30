import java.util.Scanner;
import java.util.HashMap;

public class Main1357 {

    private int n;
    private int discount;
    private int count;
    private HashMap<Integer, Integer> prices;

    public Main1357(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        this.prices = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            this.prices.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        double total = 0;

        for (int i = 0; i < product.length; i++) {
            total += prices.get(product[i]) * amount[i];
        }

        count++;

        if (count % n == 0) {
            total = total * (100 - discount) / 100.0;
        }

        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter discount frequency (n): ");
        int n = sc.nextInt();

        System.out.print("Enter discount percentage: ");
        int discount = sc.nextInt();

        System.out.print("Enter number of products: ");
        int size = sc.nextInt();

        int[] products = new int[size];
        int[] prices = new int[size];

        System.out.println("Enter product IDs:");

        for (int i = 0; i < size; i++) {
            products[i] = sc.nextInt();
        }

        System.out.println("Enter product prices:");

        for (int i = 0; i < size; i++) {
            prices[i] = sc.nextInt();
        }

        Main1357 cashier = new Main1357(n, discount, products, prices);

        System.out.print("Enter number of customers: ");
        int customers = sc.nextInt();

        for (int i = 1; i <= customers; i++) {
            System.out.print("Enter number of products for customer " + i + ": ");
            int m = sc.nextInt();

            int[] product = new int[m];
            int[] amount = new int[m];

            System.out.println("Enter product IDs:");

            for (int j = 0; j < m; j++) {
                product[j] = sc.nextInt();
            }

            System.out.println("Enter quantities:");

            for (int j = 0; j < m; j++) {
                amount[j] = sc.nextInt();
            }

            double bill = cashier.getBill(product, amount);

            System.out.println("Customer " + i + " Bill: " + bill);
        }

        sc.close();
    }
}