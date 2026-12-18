import java.util.Scanner;

public class Tarrif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char zone = sc.next().charAt(0);
        int weight = sc.nextInt();
        String haz = sc.next();
        String pri = sc.next();
        double zc = 0;
        if(zone=='N'){
            zc=weight*12;
        }
        else if(zone=='S'){
            zc = weight*15;
        }
        else if(zone=='E'){
            zc = weight*18;
        }
        else{
            zc = weight*14;
        }
        System.out.println("Zone base charge = "+zc);
        double heavy = 0;
        if(weight>50){
            heavy=0.1*zc;
            System.out.println("Heavy fee = "+heavy);
        }
        double hc = 0;
        if(haz.equals("Yes")){
            hc = 500;
            System.out.println("Hazard Escort Fee = "+hc);
        }
        double total = zc+heavy+hc;
        if(pri.equals("Yes")){
            double pc = total*1.25;
            total+=pc;
            System.out.println("Priority Total = "+ total);
        }
        System.out.println("Total = "+ total);
    }
}
