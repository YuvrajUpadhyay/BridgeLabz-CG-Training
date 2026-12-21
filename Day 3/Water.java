import java.util.Scanner;

public class Water {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Usage :");
        int us = sc.nextInt();
        double total = 0;
        if(us<=20){
            total=total+us*15;
        }
        else if(us<=50){
            int f = us-20;
            total=total+f*28;
            total=total+20*15;
        }
        else{
            int a = us-50;
            total=total+a*42;
            total=total+30*28;
            total=total+20*15;
        }
        System.out.print("Usage Charge: Rs "+total+" | ");
        if(us<15){
            total-=100;
            System.out.print("Rebate:Rs 100 | Total: Rs "+total);
        }
        else{
            double le = 0.12*total;
            total=total+le;
            System.out.println("Levy(12%): Rs "+le+"Total: Rs "+total);
        }
    }
}
