import java.util.Scanner;

public class quesno1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 System.out.println("ENTER YOUR OBTAINED MARKS:");
        int obtained = sc.nextInt();

        System.out.println("ENTER YOUR TOTAL MARKS:");
        int total = sc.nextInt();

        float percentage = (obtained * 100)/ total;

        System.out.println("Percentage: " + percentage);

        sc.close();
    }
}
