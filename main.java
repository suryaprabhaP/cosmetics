import java.util.Scanner;
public class main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your  product name:");
        String name = sc.nextLine();
        System.out.println("Enetr the product id:");
        int id = sc.nextInt();
        System.out.println("Enter the product brand:");
        String brand = sc.next();
        System.out.println("Enter the product price:");
        double price = sc.nextDouble();
        System.out.println("Enter the product category:");
        String category = sc.next();    
        System.out.println("Enter the product quantity:");
        int quantity = sc.nextInt();

        sc.close();
        
    }
}