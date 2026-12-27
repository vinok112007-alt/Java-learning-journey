import java.io.*;
import java.util.*;
public class reverse{
    public static void main (String as[])
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        StringBuilder reverse=new StringBuilder();
        for(int i=str.length()-1;i>=0;i--)
        {
            reverse.append(str.charAt(i));
        }
        System.out.println(reverse);


    }
}