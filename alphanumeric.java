import java.io.*;
import java.util.*;
public class alphanumeric {
    public static void main(String as[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String");
        String str=sc.nextLine();
        StringBuilder result=new StringBuilder();
        for(int i=0;i<str.length();i=i+2)
        {
            char ch=str.charAt(i);
            int count=str.charAt(i+1)-'0';
            for(int j=0;j<count;j++)//print panna
            {
                result.append(ch);
            }
        }
        System.out.println(result);
    }
    
}
