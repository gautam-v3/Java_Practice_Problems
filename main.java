import java.util.*;

class main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = scan.nextInt();
        }

        int left = 0;
        int zeros = 0;
        int max = 0;
        int k = 1;

        for(int right=0; right<n; right++){

            if(arr[right]==0){
                zeros++;
            }

            while(zeros>k){
                if(arr[left]==0){
                    zeros--;
                }
                left++;
            }

            max = Math.max(max, right-left+1);
        }

        System.out.print(max);
    }
}