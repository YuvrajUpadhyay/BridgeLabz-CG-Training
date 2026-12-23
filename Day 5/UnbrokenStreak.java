import java.util.Scanner;

public class UnbrokenStreak {
    public static void main(String[] args) {
        // kadane
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int sum = arr[0];
        int max = arr[0];
        for(int i=1;i<n;i++){
            sum=Math.max(sum,sum+arr[i]);
            max=Math.max(max,sum);
        }
        System.out.println("Best Unbroken Streak Total: "+max);
    }
}
