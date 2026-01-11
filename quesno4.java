import java.util.Scanner;
public class quesno4{
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("ENTER DISCOUNT SELLING PRICE");
      Integer discountprice= sc.nextInt();
      System.out.println("ENTER DISCOUNT PERCENTAGE");
      float discountpercentage= sc.nextFloat();
      float originalPrice = discountprice / (1 - discountpercentage / 100);
      System.out.println("original selling price="+ originalPrice);
     sc.close();

   } 
}