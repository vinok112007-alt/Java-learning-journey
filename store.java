public class store {
    int getsoap(int money)
    {
        int soap_price=18;
        int rem=money-soap_price;
        return rem;
    }
    public static void main(String as[])
    {
        store s1= new store();
        int remainder=s1.getsoap(20);
        System.out.println(remainder);

    }
    
}
