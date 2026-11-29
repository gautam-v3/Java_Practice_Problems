import java.util.*;
class blockswap{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int a =scan.nextInt();
        int[]arr=new int[a];
        for(int i=0;i<a;i++){
            arr[i]=scan.nextInt();
        }
        int d=scan.nextInt();
        d=d%a;
        for(int i=0;i<a;i++){
            System.out.print(arr[(i+d)%a]+" ");//for right use (i+a-d)%a
        }
    }
}