import java.util.ArrayList;
import java.util.Scanner;

public class Pascal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer>[] arr = new ArrayList[n];
        for(int i=0;i<n;i++){
            arr[i] = new ArrayList<>(i+1);
        }
        for(int i=0;i<n;i++){
            ArrayList<Integer> a = arr[i];
            a.add(1);
            for(int j=1;j<i;j++){
                int b = arr[i-1].get(j-1);
                int c = arr[i-1].get(j);
                a.add(j,b+c);
            }
            if(i>0){
                a.add(1);
            }
        }
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print(arr[i].get(j));
            }
            System.out.println();
        }
    }
}
