import java.util.Scanner;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        int sq=n*n;
        while(sq>0){
            int dig=sq%10;
            sum+=dig;
            sq=sq/10;
        }
        if(n==sum){
            System.out.print("neon num");
        }else{
            System.out.print("not neon number");
        }
    }
}