import java.util.Scanner;

public class Hotel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Room");
        char room = sc.next().charAt(0);
        System.out.println("Nights : ");
        int nights = sc.nextInt();
        System.out.println("Peak Season");
        String ps = sc.next();
        System.out.println("Weekend");
        String we = sc.next();
        System.out.println("Breakfast");
        String br = sc.next();
        double nr = 0;
        if(room=='S'){
            nr = 2500;
        }
        else if(room=='D'){
            nr = 4000;
        }
        else if(room=='U'){
            nr = 7000;
        }
        if(ps.equals("Yes")){
            nr=nr*1.25;
        }
        if(we.equals("Yes")){
            nr+=500;
        }
        if(br.equals("Yes")){
            nr+=350;
        }
        double total = nr*nights;
        System.out.println("Night Rate : Rs "+ nr);
        System.out.println("Night Total : Rs "+total);
    }
}
