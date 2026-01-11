import java.util.Scanner;

public class quesno6{
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
       System.out.println("Enter length of first parallel side:");
        float a = sc.nextFloat();
        System.out.println("Enter length of second parallel side:");
        float b = sc.nextFloat();
        System.out.println("Enter perpendicular distance:");
        float h = sc.nextFloat();
        float area = (a + b)*h/2;
        System.out.println("Area of Trapezoid ="+ area);
        sc.close();
    }
}
