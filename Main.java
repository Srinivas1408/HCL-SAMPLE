import java.util.*;
class Main
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int temp=n;
        int d=0;
        while(n!=0)
        {
            temp=n%10;
            d=d*10+temp;
            n=n/10;
        }
        System.out.println(d);

        if(n==d)
        {
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not an Palindrome");
        }
    }

}