import java.io.*;
public class alphanumeric2 {
    public static void main(String as[])
    {
        
        String str="a2b3c4";
        StringBuilder result=new StringBuilder();
        for(int i=1;i<str.length();i=i+2)
        {
            int num=str.charAt(i)-'0';
            result.append(num);

        }
        System.out.println(result);
    }
    
}
