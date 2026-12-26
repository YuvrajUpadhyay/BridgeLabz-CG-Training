import java.util.Scanner;

public class Factorization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = 2;
        while(i<=Math.sqrt(n)){
            boolean check = true;
            int j = 2;
            // this is a redundant step of checking prime , the program can work without this also because composite numbers factors has already been taken and for prime they will be divide by them only
            // so we can skip or comment this while loop
            while(j<i){
                if(i%j==0){
                    check=false;
                    break;
                }
                j++;
            }
            if(check){
                while(n%i==0){
                    System.out.print(i+",");
                    n/=i;
                }
            }
            i++;
        }
        if(n>1){
            System.out.print(n);
        }
    }
}
