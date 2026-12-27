import java.io.*;
import java.util.*;
public class stringsplit {
    public static void main(String as[])
    {
        Scanner sc=new Scanner(System.in);
        String input="/Name=\"Vinothini\"/CompanyName=\"Uniq Technlogies\"/Experience=\"14years\"";
        System.out.println("Enter key:");
        String key=sc.nextLine();
        String[] parts=input.split("/");
        for(String part:parts)
        {
            if(part.Startswith(key))
            {
                String[].value=part.split("=");
                System.out.println(value[1].replace("\"",""))
            }
        }


    }
}
