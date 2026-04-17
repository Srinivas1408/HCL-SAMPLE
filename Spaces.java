/*input
java is the programming language
output
javaistheprogramminglanguage
*/


import java.util.*;
class Spaces
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String res="";
        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            if(!(ch==' '))
            {
                res=res+ch;
            }

        }
        System.out.println(res);
    }
}