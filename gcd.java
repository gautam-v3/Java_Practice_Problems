import java.util.*;
class gcd
{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int b=scan.nextInt();
        while(a>0 && b>0){
            if(a>b){a=a%b;}
            else{b=b%a;}
        }
        System.out.print((a==0)?b:a);
    }
}