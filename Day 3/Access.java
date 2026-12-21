import java.util.Scanner;

public class Access {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Permission Code: ");
        int co = sc.nextInt();
        System.out.print("Code "+co+"-> ");
        if(co==1){
            System.out.print("View: Yes | Edit: No | Delete:No");
        }
        else if(co==2){
            System.out.print("View: No | Edit: Yes | Delete:No");
        }
        else if(co==4){
            System.out.print("View: No | Edit: No | Delete:Yes");
        }
        else if(co==5){
            System.out.print("View: Yes | Edit: No | Delete:Yes");
        }
        else if(co==6){
            System.out.print("View: No | Edit: Yes | Delete:Yes");
        }
        else if(co==7){
            System.out.print("View: Yes | Edit: Yes | Delete:Yes");
        }
    }
}
