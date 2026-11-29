import java.util.*;
class Eulerphi{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        long result=n;
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
                while(n%i==0){
                    n/=i;
                   
                } result=result-result/i;
            }
        }
        if(n>1){result=result-result/n;}
        System.out.print(result);
    }
} 
