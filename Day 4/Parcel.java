import java.util.Scanner;

public class Parcel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Fragile: ");
        String f = sc.next();
        System.out.println("Perishable: ");
        String p = sc.next();
        System.out.println("Express: ");
        String e = sc.next();
        System.out.println("Distance: ");
        int d = sc.nextInt();
        int score = 0;
        if(f.equals("Yes")){
            score+=40;
        }
        if(p.equals("Yes")){
            score+=50;
        }
        if(e.equals("Yes")){
            score+=30;
        }
        if(d>200){
            score+=20;
        }
        String t = "";
        if(score>=80){
            t = "Tier-1 Urgent";
        }
        else if(score>=40 && score<80){
            t="Tier-2 Fast";
        }
        else{
            t="Tier-3 Standard";
        }
        System.out.print("Priority Score: "+score+" | Tier: "+t);
    }
}
