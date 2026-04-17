import java.util.*;
class Reversenum
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(); //123
        int rev=0;
        while(n!=0)
        {
            int temp=n%10; //3
            rev=rev*10 +temp; //0+3=3
            n=n/10; //13
        }
        System.out.println(rev);

    }  
}