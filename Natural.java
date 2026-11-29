import java.util.*;
class Natural{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int a =scan.nextInt();
        scan.nextLine();
        String[] arr=new String[a];
        for(int i=0;i<a;i++){
            arr[i]=scan.nextLine();
        }
        for(int i=0;i<a;i++){
            Arrays.sort(arr,Comparator.comparing(x->Integer.parseInt(x.replaceAll("\\D",""))));

        }
        for(int x=0;x<a;x++){
            System.out.print(arr[x]+" ");
        }
    }
}