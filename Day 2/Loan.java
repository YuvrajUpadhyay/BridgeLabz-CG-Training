import java.util.Scanner;

public class Loan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Credit Score: ");
        int score = sc.nextInt();
        System.out.println("Annual Income: Rs ");
        long inc = sc.nextLong();
        System.out.println("Debt Ratio: ");
        int deb = sc.nextInt();
        if(score<600){
            System.out.println("Rejected");
        }
        else if(score>=600 && score<750 && deb<=35 && inc>=400000){
            System.out.println("Approved (Standard 11.5%)");
        }
        else if(score>=750 && deb<=40){
            System.out.println("Approved (Prime 9.0%)");
        }
        else{
            System.out.println("Manual Review");
        }
    }
}
