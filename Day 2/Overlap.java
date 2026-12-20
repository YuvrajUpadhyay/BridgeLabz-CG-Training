import java.util.Scanner;

public class Overlap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] point1 = new int[2];
        System.out.println("Point 1 :");
        point1[0] = sc.nextInt();
        point1[1] = sc.nextInt();
        int[] point2 = new int[2];
        System.out.println("Point 2 :");
        point2[0] = sc.nextInt();
        point2[1] = sc.nextInt();
        int[] point3 = new int[2];
        System.out.println("Point 3 :");
        point3[0] = sc.nextInt();
        point3[1] = sc.nextInt();
        int[] point4 = new int[2];
        System.out.println("Point 4 :");
        point4[0] = sc.nextInt();
        point4[1] = sc.nextInt();
        int width = Math.min(point2[0],point4[0])-Math.max(point1[0],point3[0]);
        int height = Math.min(point2[1],point4[1])-Math.max(point1[1],point3[1]);
        if(width>0 && height>0){
            System.out.println("Zones Overlap : Yes");
            System.out.println("Overlap Area: "+(height*width)+"sq.m");
        }
        else{
            System.out.println("Zones Overlap : No");
        }
    }
}
