import java.util.Scanner;

public class Coin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int paid = 2000;
        int fair = 637;
        int change = paid-fair;
        if(change>500){
            int rem = change/500;
            change=change-500*rem;
            System.out.print("500x"+rem);
        }
        if(change>200){
            int rem = change/200;
            change=change-200*rem;
            System.out.print(" | 200x"+rem);
        }
        if(change>100){
            int rem = change/100;
            change=change-100*rem;
            System.out.print(" | 100x"+rem);
        }
        if(change>50){
            int rem = change/50;
            change=change-50*rem;
            System.out.print(" | 50x"+rem);
        }
        if(change>10){
            int rem = change/10;
            change=change-10*rem;
            System.out.print(" | 10x"+rem);
        }
        if(change>2){
            int rem = change/2;
            change=change-2*rem;
            System.out.print(" | 2x"+rem);
        }
        if(change==1){
            int rem = change/1;
            change=change-1*rem;
            System.out.print(" | 1x"+rem);
        }
    }
}
