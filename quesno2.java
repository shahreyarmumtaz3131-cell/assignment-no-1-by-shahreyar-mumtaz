import java.util.Scanner;
public class quesno2{
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("ENTER RADIUS OF CIRCLE:");
       float radius= sc.nextFloat();
       float pi =3.14f;
       float area=pi*radius*radius;
       float circumference=2*pi*radius;
       System.out.println("AREA OR CIRCLE="+ area);
       System.out.println("circumference of circle="+ circumference);

sc.close();
    }
}