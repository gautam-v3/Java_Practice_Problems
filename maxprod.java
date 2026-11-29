import java.util.*;
class maxprod{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int a =scan.nextInt();
        int []arr=new int[a];
        for(int i=0;i<a;i++){
            arr[i]=scan.nextInt();
        }
        int max=Integer.MIN_VALUE;
        for(int i=0;i<a;i++){
            int product=1;
            for(int j=i;j<a;j++){
                product*=arr[j];
                 max=Math.max(max,product);
            }
            
        }System.out.print(max);
    }
}