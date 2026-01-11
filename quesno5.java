import java.util.Scanner;

public class quesno5  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 System.out.println("Enter voltage:");
        float voltage = sc.nextFloat();
        System.out.println("Enter ampere:");
        float current = sc.nextFloat();
        float power = voltage * current;
        System.out.println("Power Consumption ="+ power);
        sc.close();
    }
}
