public class Addition
{
    int a=10;
    int b=5;
    void add()
    {
        //int a=100;
        //int b=100;
        int total=a*b;
        System.out.println(total);
    }
    public static void main(String[] args)
    {
        Addition sum=new Addition();
        sum.add();
    }
}