import java.util.Scanner;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sq=n*n;
        int temp=n;
        int rev=0;
        while(temp>0){
            int rem=temp%10;
            rev=rev*10+rem;
            temp/=10;
        }
        int revsq=rev*rev;
        int rev1=0;
        while(revsq>0){
            int rem1=revsq%10;
            rev1=rev1*10+rem1;
            revsq/=10;
        }
        if(rev1==sq){
            System.out.print("Adam number");
        }else{
            System.out.print("not a adam number");
        }
    }
}