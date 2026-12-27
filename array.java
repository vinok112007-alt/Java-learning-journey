/*class array
{
    public static void main(String as[])
    {
        String[] playlist={"song1","song2","song3"};
        System.out.println(playlist[2]);
    }
}*/
/*import java.util.*;
class array
{
    public static void main(String as[])
    {
        int[] score=new int[5];
        Scanner sc=new Scanner(System.in);
        score[0]=sc.nextInt();
        score[1]=sc.nextInt();
        score[2]=sc.nextInt();
        score[3]=sc.nextInt();
        score[4]=sc.nextInt();
        int sum= score[0]+ score[1]+ score[2]+ score[3]+ score[4];
        System.out.println("Total of the score:");
        System.out.println(sum);



    }
}*/
//combination of array and for loop..............
/*import java.util.*;
class array
{
    public static void main(String as[])
    {
        Scanner sc=new Scanner(System.in);
        int[] score=new int[5];
        for(int i=0;i<=4;i++)
        {
            score[i]=sc.nextInt();

        }
        for(int i=0;i<=4;i++)
        {
            System.out.println("Input of the "+i+" number is");
            System.out.println(score[i]);
        }
       
    }
}*/
/*import java.util.*;
class array
{
    public static void main(String as[])
    {
        Scanner sc=new Scanner(System.in);
        int[] mark=new int[10];
        for(int i=0;i<=9;i++)
        {
            mark[i]=sc.nextInt();
        }
        for(int i=0;i<=9;i++)
        {
            System.out.println("The number of "+i+" is:");
            System.out.println(mark[i]);
        }
    }
}*/
/*class demo
{
    public static void main(String as[])
    {
        for(int i=1;i<=10;i++)
        {
            System.out.println("2*"+i+"="+2*i);
        }
    }
}*/
/*import java.util.*;
class array
{
    public static void main(String as[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("size of the array:");
        int n=sc.nextInt();
        int[] mark=new int[n];
        System.out.println("input of the element in the array:");
        for(int i=0;i<n;i++)
        {
            mark[i]=sc.nextInt();
        }
            int middle=n/2;
            System.out.println("Value of the middle element:");
            System.out.println(mark[middle]);
    }
}*/
//nested loop...............
/*class array
{
    public static void main(String as[])
    {
        for(int teacher=1;teacher<=3;teacher++)
         for(int count=1;count<=5;count++)
         {
            System.out.println("Vino");
         }
    }
}*/
/*class array
{
    public static void main(String as[])
    {
        for(int i=1;i<=3;i++)
        {
         for(int star=1;star<=3;star++)
         {
            System.out.print("*");
         }
         System.out.println();
        }
    }
}*/
/*class array
{
    public static void main(String as[])
    {
        for(int i=1;i<=3;i++)
        {
         for(int star=1;star<=i;star++)
         {
            System.out.print("*");
         }
         System.out.println();
        }
    }
 }*/

