public class Arthimatic
{
    String getname(String name)
    {
        return name;
    }
    int sub(int a,int b)
    {
        return a-b;
    }
    int mul(int a,int b)
    {
        return a*b;
    }
    int div(int a,int b)
    {
        return a/b;
    }
    public static void main(String[] args)
    {
        
        Arthimatic sum=new Arthimatic();
        int a=sum.add("Srinivas");
        System.out.println(a);
        
    
    }
}