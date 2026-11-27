import java.util.*;
/*class Movehyp{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        String n=scan.nextLine();
        StringBuilder hyphens=new StringBuilder();
        StringBuilder others=new StringBuilder(); 
        for(int i=0;i<n.length();i++){
            char c=n.charAt(i);
            if(c=='-'){hyphens.append(c);}
            else{others.append(c);} 
            }System.out.print(hyphens.toString()+others.toString());
        }
        
    }*/
class Movehyp{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        String s=scan.nextLine();
       char[] arr = s.toCharArray();
        int j=s.length()-1;
        for(int i=j;i>=0;i--){
            if(arr[i]!='-'){
                char c =arr[i];
                arr[i]=arr[j];
                arr[j]=c;
                j--;
            }

        }System.out.print(String.valueOf(arr));

    }
}
