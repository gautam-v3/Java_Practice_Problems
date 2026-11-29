import java.util.*;
class weighted{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        String a=scan.nextLine();
        int k=scan.nextInt();
        HashSet<String> list=new HashSet<>();
        for(int i=0;i<a.length();i++){
            int sum=0;
            for(int j=i;j<a.length();j++){
                sum+=a.charAt(j)-'a'+1;
                if(sum==k){
                    list.add(a.substring(i,j+1));
                }
                if(sum>k){break;}
            }
        }System.out.print(list.size());
    }
}