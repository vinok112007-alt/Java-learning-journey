import java.io.*;
import java.util.*;
public class solution{
    public static void main(String as[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++)
        {
            System.out.println("Array elements " + i + ": " + arr[i]);
        }

    }

}