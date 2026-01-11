import java.util.Scanner;

public class quesno8{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first side of triangle:");
        float a = sc.nextFloat();
        System.out.println("Enter second side of triangle:");
        float b = sc.nextFloat();
        System.out.println("Enter third side of triangle:");
        float c = sc.nextFloat();
        float s =(a+b+c)/2;
        double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        System.out.println("Area of Triangle="+area);
        sc.close();
    }
}
