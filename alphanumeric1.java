import java.io.*;
import java.util.*;
public class alphanumeric1{
    public static void main(String as[])
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        StringBuilder result=new StringBuilder();
        for(int i=0;i<str.length();i=i+2)
        {
            char ch=str.charAt(i);
            result.append(ch);
        }
        System.out.println(result);
    }
}