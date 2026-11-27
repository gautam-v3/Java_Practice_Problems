import java.util.*;
class Jospheus{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int k=scan.nextInt();
        int ans=0;
        for(int i=2;i<n;i++){
            ans=(n+k)%i;
        }
        System.out.print(ans);
    }
}