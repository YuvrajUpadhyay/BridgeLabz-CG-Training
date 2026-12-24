import java.util.Scanner;

public class Diamond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Half Height: ");
        int h = sc.nextInt();
        int a = h-1;
        int l = 0;
        for(int i=a;i>=0;i--){
            for(int j=i;j>0;j--){
                System.out.print(" ");
            }
            System.out.print("*");
            int m=l;
            while(m>0){
                System.out.print(" ");
                m--;
            }
            if(l==0){
                l=1;
            }
            else{
                System.out.print("*");
                l+=2;
            }
            System.out.println();
        }
        l-=4;
        for(int i=1;i<=a;i++){
            for(int j=i;j>0;j--){
                System.out.print(" ");
            }
            System.out.print("*");
            int m=l;
            while(m>0){
                System.out.print(" ");
                m--;
            }
            if(l>0){
                System.out.print("*");
                l-=2;
            }
            System.out.println();
        }
    }
}
