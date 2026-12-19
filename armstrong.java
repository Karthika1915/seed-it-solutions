import java.util.Scanner;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        int temp=n;
        int count=0;
        while(temp>0){
            count++;
            temp=temp/10;
        }
        temp=n;
        while(temp>0){
            int rem=temp%10;
            int i=1;int pow=1;
            while(i<=count){
                pow=pow*rem;
                i++;
            }
            sum=sum+pow;
            temp=temp/10;
        }
        if(sum==n){
            System.out.println("Armstrong");
        }else{
            System.out.println("not a armstrong");
        }
    }
}