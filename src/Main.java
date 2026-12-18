import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // reading input: provided for you
        Product[] products = new Product[10];  // an array with room for 10 products
        int count = 0;                         // how many products are stored so far
        int choice;

        do {
                    System.out.println("\n--- Campus Cafe Inventory ---");
                    System.out.println("1. Add product");
                    System.out.println("2. Display all products");
                    System.out.println("3. Total stock value");
                    System.out.println("4. Average price");
                    System.out.println("5. Restock a product");
                    System.out.println("6. Duplicate a product");
                    System.out.println("0. Exit");
                    System.out.print("Choose: ");
                    choice = sc.nextInt();
                    sc.nextLine();   // clears the leftover newline after nextInt()
                    if (choice < 0 || choice > 6) {
                        System.out.println("Invalid choice, try again.");
                    }
                    switch (choice) {
                        case 1:
                            System.out.print("Name: ");
                            String name = sc.nextLine();
                            System.out.print("Price: ");
                            double price = sc.nextDouble();
                            System.out.print("Quantity: ");
                            int quantity = sc.nextInt();
                            sc.nextLine();
                            if (count >= products.length) {
                                System.out.println("There is no enough products to display.");
                            }
                            else if (price <= 0 || quantity < 0) {
                                System.out.println("Invalid price or quantity, try again.");
                            }
                            else {
                                products[count] = new Product(name, price, quantity);
                                count++;
                            }
                            break;
                        case 2:
                            if (count == 0) {
                                System.out.println("There is no product to display.");
                            } else {
                                for (Product product : products) {
                                    if (product != null) {
                                        product.display();
                                    }
                                }
                            }
                            break;
                        case 3:
                            double stockValue = 0;
                            for (Product product : products) {
                                if (product != null) {
                                    stockValue += product.stockValue();
                                }
                            }
                            System.out.println("Total stock value: " + stockValue);
                            break;
                        case 4:
                            double restockValue = 0;
                            for (Product product : products) {
                                if (product != null) {
                                    restockValue += product.stockValue();
                                }
                            }
                            double averagePrice = restockValue / count;
                            System.out.println("Average price: " + (int) averagePrice);
                            break;
                        case 5:
                            System.out.print("Product number: ");
                            int num = sc.nextInt();
                            System.out.print("Quantity to add: ");
                            int extra = sc.nextInt();
                            sc.nextLine();
                            if (num < 1 || extra > 0) {
                                products[num - 1].quantity += extra;
                            } else {
                                System.out.println("Invalid number, try again.");
                            }
                            break;
                        case 6:
                            System.out.print("Product number: ");
                            int n = sc.nextInt();
                            sc.nextLine();
                            if (n >= 1 && n <= count && count < products.length) {
                                products[count] = new Product(products[n-1]);
                                count++;
                            } else {
                                System.out.println("Error: Invalid product number or inventory is full.");
                            }
                            break;
                        case 0:
                            System.out.println("Goodbye!");
                            break;
                    }
                } while (choice != 0);
                System.out.println("Products created in total: " + Product.totalProducts);
            }

    }
