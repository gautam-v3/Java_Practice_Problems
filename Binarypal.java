import java.util.*;
class Binarypal{
    public static void main(String[] args){
        Scanner scan=new Scanner (System.in);
        String a=scan.nextLine();
        int i=0;
        int j=a.length()-1;
        while(i<j){
            if(a.charAt(i)!=a.charAt(j)){
                System.out.print("Not a palindrome");
                break;
            }
            else{
                i++;
                j--;
            }
        }System.out.print("its a palindrome");
    }
}



