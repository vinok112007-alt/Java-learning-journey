import java.util.*;
public class find {
    void evenorodd(int num)
    {
        if(num%2==0)
        {
            System.out.println("Even");
        }
        else{
             System.out.println("odd");
        }

    }
    public static void main(String as[])
    {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        find f1=new find();
        f1.evenorodd(num);
        

    }
    
    
}

