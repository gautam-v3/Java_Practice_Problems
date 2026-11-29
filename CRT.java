import java.util.*;
class CRT{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        long M=1;
        int [] m=new int[n];
        int [] a=new int[n];
        for(int i=0;i<n;i++){
            m[i]=scan.nextInt();
            M=M*m[i];
        }
        for(int i=0;i<n;i++){
            a[i]=scan.nextInt();
            
        }
        long x=0;
        for(int i=0;i<n;i++){
            long p=M/m[i];
            int y=1;
            while((p*y)%m[i]!=1){y++;}
            x=x+a[i]*p*y;
        }System.out.print(x%M);

    }
}