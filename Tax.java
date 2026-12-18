import java.util.Scanner;

public class Tax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double inc = sc.nextDouble();
        double tax = 0;
        if(inc>300000){
            tax=0.05*inc;
        }
        else if(inc>700000){
            tax=0.1*inc;
        }
        else if(inc>1200000){
            tax=0.15*inc;
        }
        double cess = 0.04*tax;
        double totaltax = tax+cess;
        System.out.println("base tax = "+tax);
        System.out.println("cess = "+ cess);
        System.out.println("total tax = "+totaltax);

    }
}
