import java.util.*;
class Majority{
    public static void main(String[] args){
        Scanner scan =new Scanner(System.in);
        int a =scan.nextInt();
        int [] arr=new int[a];
        for(int i=0;i<a;i++){
            arr[i]=scan.nextInt();
        }
        int majority=0;
        int res=0;
        for(int i=0;i<a;i++){
            if(majority==0){
                res=arr[i];
            }  
                majority+=arr[i]==res?1:-1;
        }System.out.print(res);
    }
}