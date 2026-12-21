import java.util.Scanner;

public class Score {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Marks: ");
        String m = sc.nextLine();
        String[] ma = m.split(",");
        double per = 0;
        for(String l:ma){
            int a = Integer.parseInt(l);
            per+=a;
        }
        per/=3;
        System.out.print(per+"% | ");
        double s = per/10;
        System.out.print("Score: "+s+"/10 | Standing: ");
        boolean flag = true;
        for(String l:ma){
            int a = Integer.parseInt(l);
            if(a<40){
                flag=false;
                 break;
            }
        }
        if(!flag){
            System.out.print("Fail");
        }
        else if(s>=8.5){
            boolean check = true;
            for(String l:ma){
                int a = Integer.parseInt(l);
                if(a<50){
                    check=false;
                    break;
                }
            }
            if(check){
                System.out.print("First Division with Distinction");
            }
        }
        else if(s>=6){
            System.out.print("First Division");
        }
        else if(s>=4){
            System.out.print("Pass");
        }
        else{
            System.out.print("Fail");
        }
    }
}
