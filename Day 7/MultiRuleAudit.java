import java.util.Scanner;

public class MultiRuleAudit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int total = 0;
        for(int num:arr){
            if(num==0){
                System.out.println("Skipped canceled slip");
                continue;
            }
            if(num==99999){
                System.out.println("Emergency freeze triggered!");
                break;
            }
            total+=num;
        }
        System.out.println("Audited Valid Total: Rs "+total);
    }
}
