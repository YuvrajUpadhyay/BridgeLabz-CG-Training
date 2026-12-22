import java.util.Scanner;

public class Train {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Departure: ");
        String de = sc.next();
        System.out.print("Travel Duration: ");
        int mi = sc.nextInt();
        String[] dep = de.split(":");
        int h = Integer.parseInt(dep[0]);
        int m = Integer.parseInt(dep[1]);
        int tt = h*60+m+mi;
        int d = tt/1440;
        int rm = tt-d*1440;
        int rh = rm/60;
        int rmm = rm-rh*60;
        System.out.print("Arrival Time: ");
        if(rh<=9){
            System.out.print("0");
        }
        System.out.print(rh+":");
        if(rmm<=9){
            System.out.print("0");
        }
        System.out.print(rmm);
        if(d>0){
            System.out.print(" (+"+d+" day)");
        }
    }
}
