import java.util.ArrayList;
import java.util.Scanner;

public class Cleaner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] mat = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                mat[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        ArrayList<int[]> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j]==0){
                    list.add(new int[]{i,j});
                }
            }
        }
        int s = list.size();
        for(int k = 0;k<s;k++){
            int[] p = list.get(k);
            int x = p[0];
            int y = p[1];
            for(int j=0;j<m;j++){
                mat[x][j] = 0;
            }
            for(int i=0;i<n;i++){
                mat[i][y] = 0;
            }
        }
        for(int[] mp:mat){
            for(int ma:mp){
                System.out.print(ma+" ");
            }
            System.out.println();
        }
    }
}
