import java.util.Scanner;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int sum=0;
        while(temp>0){
            int dig=temp%10;
            long fact=1;
            for(int i=1;i<=dig;i++){
                fact=fact*i;
            }
            sum+=fact;
            temp=temp/10;
        }
        if(n==sum){
            System.out.print("strong num");
        }else{
            System.out.print("not strong number");
        }
    }
}