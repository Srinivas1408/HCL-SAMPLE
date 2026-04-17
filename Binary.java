import java.util.*;
class Binary
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String pwd=sc.next();
        int result=minflip(pwd);
        System.out.println(result);
    }
    public static int minflip(String pwd)
    {
        int count=0;
        for(int i=0;i<pwd.length()-1;i=i+2)
        {
            if(pwd.charAt(i) != pwd.charAt(i))
            {
                count=count+1;
            }
        }
        return count;
    }
}