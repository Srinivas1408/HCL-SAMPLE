public class Hello
{
    static void iphone()
    {
        System.out.println("This is Iphone");
        samsumg();
    }
    static void samsumg()
    {
        System.out.println("This is samsumg");
        vivo();
    }
    static void vivo()
    {
        System.out.println("This is VIvo");
    }

    public static void main(String[] args)
    {
        Hello mob=new Hello();
        mob.iphone();
        mob.samsumg();
        mob.vivo();
    }

}