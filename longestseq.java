import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.next();

        int left=0, zeros=0, max=0;
        int k=1;

        for(int right=0; right<s.length(); right++){

            if(s.charAt(right)=='0'){
                zeros++;
            }

            while(zeros>k){
                if(s.charAt(left)=='0'){
                    zeros--;
                }
                left++;
            }

            max=Math.max(max,right-left+1);
        }

        System.out.print(max);
    }
}