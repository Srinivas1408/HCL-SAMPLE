import java.util.*;
class Fibonacci
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Fibonacci(n);
    }
    public static void  Fibonacci(int n)
    {
        int a=0,b=1;
        for(int i=0;i<n;i++)
        {
            System.out.println(a+" ");
            int c=a+b;
            a=b;
            b=c;
        }
        

    }
}