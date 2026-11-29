import java.util.*;
class maxeqi{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int a =scan.nextInt();
        int [] arr=new int[a];
        long total=0;
        for(int i=0;i<a;i++){
            arr[i]=scan.nextInt();
            total+=arr[i];
        }
        long max=Long.MIN_VALUE;
        long left=0;
        for(int i=0;i<a;i++){
            left+=arr[i];
            long right=total-left+arr[i];// if asked max eqi sum add this  and removefor balanced partition 
            if(right==left){
                max=Math.max(left,max);
            }
        }System.out.print(max==Long.MIN_VALUE?-1:max);
    }
}