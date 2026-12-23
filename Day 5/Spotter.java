import java.util.Arrays;
import java.util.Scanner;

public class Spotter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        int count = 1;
        int max = 1;
        for(int i=1;i<n;i++){
            if(arr[i]==arr[i-1]+1){
                count++;
            }
            else if(arr[i]==arr[i-1]){
                continue;
            }
            else{
                count = 1;
            }
            max = Math.max(max, count);
        }
        System.out.println("Longest Consecutive Run Length: "+max);
    }
}
