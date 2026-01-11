import java.util.Scanner;
public class quesno3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter original selling price:");
        int originalPrice = sc.nextInt();
        System.out.println("Enter discount percentage:");
        float discountPercent = sc.nextFloat();
        float discount = originalPrice * discountPercent / 100;
        float discountedPrice = originalPrice - discount;
        System.out.println("Discounted Selling Price="+ discountedPrice);
        sc.close();
    }
}
