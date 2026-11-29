import java.util.*;
class Leaders{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int n=scan.nextInt();
        int []arr=new int[n];
        for(int i=0;i<n;i++){arr[i]=scan.nextInt();}
        ArrayList<Integer> ans=new ArrayList<>();
        int r=arr[arr.length -1];
        ans.add(r);
        for(int i=arr.length-2;i>0;i--){
            if(arr[i]>r){ans.add(arr[i]);
            r=arr[i];}

        }
        Collections.reverse(ans);
        for(int x:ans){
            System.out.print(x+" ");
        }
    }
}