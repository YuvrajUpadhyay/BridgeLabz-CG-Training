import java.util.Scanner;

public class Quadratic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Coefficients: ");
        System.out.println("a = ");
        int a = sc.nextInt();
        System.out.println("b = ");
        int b = sc.nextInt();
        System.out.println("c = ");
        int c = sc.nextInt();
        double d = (b*b)-4*a*c;
        System.out.println("Discriminant = "+d);
        if(d>0){
            System.out.println("Nature : Two Real roots");
            double root1 = (-b+Math.sqrt(d))/2*a;
            double root2 = (-b-Math.sqrt(d))/2*a;
            System.out.println("root1 = "+root1);
            System.out.println("root2 = "+root2);
        }
        else if(d==0){
            System.out.println("Single Root");
            System.out.println(-b+Math.sqrt(d)/2*a);
        }
        else{
            System.out.println("Complex (No Real Roots)");
        }
    }
}
