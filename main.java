import java.util.Scanner;
public class main
{
    public static void main(String []args)
    {
        int a=0;
        Scanner scanner=new Scanner(System.in);
        int number;
        System.out.println("Enter the number of expenses you wanna enter(1 more than number you want to enter");
        number=scanner.nextInt();
        String description[]=new String[number];
         System.out.println("Enter the  description ");
       do
        {
            description[a]=scanner.nextLine();
            if(!description[a].equals(""))
            System.out.println(" next");
            a++;
         }
          while( a<description.length);
        System.out.println("Description");
        System.out.println("-----------");
        for(int i=0;i<a;i++)
        {
        System.out.println(description[i]);
    }
}
}