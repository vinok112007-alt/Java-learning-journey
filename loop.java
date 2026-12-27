/*class loop
{
    public static void main(String as[])
    {
        int i=1;
        while(i<=10)
        {
            System.out.println(i);
            i=i+1;
        }
        
    }
}*/
//random number generate..............
/*import java.util.Random;
class loop
{
    public static void main(String as[])
    {
        Random rand=new Random();
        int newnum=rand.nextInt(11);
        System.out.println(newnum);

    }
}*/
/*import java.util.Random;
class loop
{
    public static void main(String as[])
    {
        Random rand=new Random();
        int newnum=0;
        while(newnum!=5)
        {
            newnum=rand.nextInt(10);
            System.out.println(newnum);
        }
    }
}*/
//do while..............
/*class loop
{
    public static void main(String as[])
    {
        int i=1;
        do{
            System.out.println("Vino");
            i=i+1;
        }while(i<=2);
    }
}*/
import java.util.*;
class loop
{
    public static void main(String as[])
    {
        Scanner sc=new Scanner(System.in);
        int a=0;
        do
        {
            System.out.println("Enter the number greater then 10");
            a=sc.nextInt();
        }while(a<10);
    }
}

