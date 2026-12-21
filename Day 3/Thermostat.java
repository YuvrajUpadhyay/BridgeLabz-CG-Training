import java.util.Scanner;

public class Thermostat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Season");
        char s = sc.next().charAt(0);
        sc.nextLine();
        System.out.println("Room Temp: ");
        String t = sc.nextLine();
        String[] te = t.split(" ");
        int tem = Integer.parseInt(te[0]);
        if(s=='S'){
            System.out.print("Season: Summer | Temp: "+t+" -> Mode: ");
            if(tem>28){
                System.out.print("High Cool");
            }
            else if(tem>=23 && tem<=28){
                System.out.print("Eco Heat");
            }
            else{
                System.out.print("Fan Only");
            }
        }
        else{
            System.out.print("Season: Winter | Temp: "+t+" -> Mode: ");
            if(tem<16){
                System.out.print("High Heat");
            }
            else if(tem>=16 && tem<=22){
                System.out.print("Eco Heat");
            }
            else{
                System.out.print("Fan Only");
            }
        }
    }
}
