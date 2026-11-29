import java.util.*;
class kadane{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int m=scan.nextInt();
        int [] arr=new int[m];
        for(int i=0;i<m;i++){
            arr[i]=scan.nextInt();
        }
        int max=arr[0];
        int sum=arr[0];
        for(int i=1;i<m;i++){
            sum=Math.max(arr[i],sum+arr[i]);
            max=Math.max(max,sum);
        }
        System.out.print(max);
    }
}