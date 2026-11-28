import java.util.*;
class Quicksort{
    static int partition(int arr[],int low,int high){
        int pivot=arr[low];
        int i=low;
        int j=high+1;
        while(i<j){
        do{
            i++;
        }while(i<high && arr[i]<pivot);
        do{
            j--;
        }while(j>low && arr[j]>pivot);
        if(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            
        }}
        int temp=arr[low];
        arr[low]=arr[j];
        arr[j]=temp;
        
    return j;
    }
    static void quicksort(int[] arr,int low,int high){
        if(low<high){
            int p=partition(arr,low,high);
            quicksort(arr,low,p-1);
            quicksort(arr,p+1,high);

        }
    }
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int a =scan.nextInt();
        int[] arr=new int[a];
        for(int i=0;i<a;i++){
            arr[i]=scan.nextInt();
        }
        quicksort(arr,0,a-1);
        for(int x:arr){
            System.out.print(x+" ");
        }

    }
}