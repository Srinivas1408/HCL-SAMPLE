import java.util.*;
class MiddleElement
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<=size-1;i++)
        {
            arr[i]=sc.nextInt();
        }
        int index=(arr.length/2);
        if(arr.length%2==0)
        {
            System.out.println(arr[index-1]+" "+arr[index]);
        }
        else
        {
            System.out.println(arr[index]);
        }




        
        //System.out.println(arr[index]);

    }
}