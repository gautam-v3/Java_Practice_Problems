import java.util.*;
class Maze{
    static int n;
    static int[][] maze,sol;
    static boolean solve(int i,int j){
        if(i<0||j<0||i>=n||j>=n||maze[i][j]==0||sol[i][j]==1){
            return false;
        }
        sol[i][j]=1;
        if(i==n-1 && j==n-1){
            return true;
        }
        if(solve(i+1,j)||solve(i,j+1)||solve(i-1,j)||solve(i,j-1)){return true;}
        sol[i][j]=0;
        return false;
    }
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        n=scan.nextInt();
        maze=new int[n][n];
        sol=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                maze[i][j]=scan.nextInt();
            }
        }
        if(solve(0,0)){
             for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print(sol[i][j]+" ");
                
            }
        }
            
        }else{
            System.out.print("No solution");
        }
    }
}