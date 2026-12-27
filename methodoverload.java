public class methodoverload {
    void sum(int a,int b)
    {
        System.out.println("Sum of two numbers:"+(a+b));

    }
    void sum(int a, int b,int c)
    {
        System.out.println("Sum of three numbers:"+(a+b+c));
    }
    
    public static void main(String as[])
    {
        methodoverload obj=new methodoverload();
        obj.sum(10,20);
        obj.sum(10,20,30);

    }
    
}
