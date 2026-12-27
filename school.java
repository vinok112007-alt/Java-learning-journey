import java.util.*;
public class school {
    String passorfail(int score)
    {
        if(score<35)
        {
            return "Fail";

        }
        else{
           return "pass";

        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int score=sc.nextInt();
        school s1=new school();
        String result=s1.passorfail(score);
        System.out.println(result);
        
    }
    
}
