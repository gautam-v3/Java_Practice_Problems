import java.util.*;
class Stroboprobatic{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
        int i=0;
        int j=s.length()-1;
        while(i<=j){
              char a=s.charAt(i);
              char b=s.charAt(j);
              if((a=='0'&&b=='0')||
                  (a=='1'&&b=='1')||
                  (a=='6'&&b=='9')||
                  (a=='9'&&b=='6')||
                  (a=='8'&&b=='8')){
                    i++;
                    j--;
                  }
                else{
                System.out.print("false");
                return;
                }
   
        }System.out.print("s palindrome");
    }
}