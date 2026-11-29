import java.util.*;
class toggle{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int []arr=new int[a+1];
        int o=scan.nextInt();
        for(int i=0;i<o;i++){
            int x=scan.nextInt();
            for(int j=x;j<a;j+=x){
                arr[j]=arr[j]^1;
            }
        }
        for(int i=1;i<=a;i++){
            System.out.print(arr[i]+" ");
        }
    }
}