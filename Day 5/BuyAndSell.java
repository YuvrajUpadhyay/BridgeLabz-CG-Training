import java.util.Scanner;

public class BuyAndSell {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int b = arr[0];
        int s = arr[0];
        int mi = arr[0];
        int profit = 0;
        for(int i=1;i<n;i++){
            int d = arr[i]-mi;
            if(d>profit){
                profit=d;
                b=mi;
                s=arr[i];
            }
            mi = Math.min(mi,arr[i]);
        }
        System.out.println("Best Trade Profit: Rs "+profit+" (Buy @ Rs "+b+", Sell @ Rs "+s);
    }
}
