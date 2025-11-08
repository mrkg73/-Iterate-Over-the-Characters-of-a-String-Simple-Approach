import java.util.Scanner;
public class Main
{
    public static void main(String[] args)
    {
     //Taking input from user
     Scanner sc = new Scanner(System.in);
     System.out.println("Please enter your string: ");
     String str =sc.nextLine();

     // Getting the length of the string
     int len =str.length();

     //Printing the Characters of the string
     for (int i=0; i<len; i++ )
     {
         System.out.print(str.charAt(i)+" ");
     }

    }

}
