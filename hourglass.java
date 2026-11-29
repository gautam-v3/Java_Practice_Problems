import java.util.*;
class hourglass{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int a =scan.nextInt();
        int b=scan.nextInt();
        int [][]arr=new int[a][b];
        for(int i=0;i<a;i++){
            for(int j=0;j<b;j++){
                arr[i][j]=scan.nextInt();
            }
        }
        int max=Integer.MIN_VALUE;   
        for(int i=0;i<=a-3;i++){
            for(int j=0;j<=b-3;j++){
                int sum=arr[i][j]+arr[i][j+1]+arr[i][j+2]+
                                 arr[i+1][j+1]+
                        arr[i+2][j]+arr[i+2][j+1]+arr[i+2][j+2];
                        max=Math.max(sum,max);
            }
        }
        System.out.print(max);
    }
}