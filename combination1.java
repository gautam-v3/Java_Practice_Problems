import java.util.*;

class combination1 {
    static void combo(int[] arr, int start, int r, String s) {

        if(r == 0){
            System.out.println(s);
            return;
        }

        for(int i=start; i<arr.length; i++){
            combo(arr, i+1, r-1, s+arr[i]+" ");
        }
    }

    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();
        int[] arr = new int[n];

        for(int i=0; i<n; i++){
            arr[i] = scan.nextInt();
        }

        int r = scan.nextInt();

        combo(arr, 0, r, "");
    }
}