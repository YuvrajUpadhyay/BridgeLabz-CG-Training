import java.util.Scanner;

public class Terrain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] mat = new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                mat[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        int[] m = new int[3];
        for(int j=0;j<3;j++){
            int ma = 0;
            for(int i=0;i<3;i++){
                ma=Math.max(ma,mat[i][j]);
            }
            m[j] = ma;
        }
        int[] l = new int[3];
        for(int i=0;i<3;i++){
            int mi = Integer.MAX_VALUE;
            for(int j=0;j<3;j++){
                mi=Math.min(mi,mat[i][j]);
            }
            l[i] = mi;
        }
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                if(mat[i][j]==m[j] && mat[i][j]==l[i]){
                    System.out.println("Saddle Point: "+mat[i][j]+" at (Row "+(i+1)+",Col "+(j+1)+")");
                }
            }
        }
    }
}
