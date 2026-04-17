import java.util.*;
class Armstrong
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0,temp=n;
        while(temp>0)
        {
            int d=temp%10;
            sum=sum+(d*d*d);
            temp=temp/10;
        }
        System.out.println(sum);

        if(n==sum)
        {
            System.out.println("Armstrong number");
        }
        else
        {
        System.out.println("Not an Armstrong number");
        }
    }
}