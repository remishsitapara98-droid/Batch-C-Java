import java.util.Scanner;
public class Card {
    


public static void main(String args[])
{
    System.out.println("jai ho");
    Scanner sc=new Scanner(System.in);

    String name;
    int age;
    
    System.out.println("Enter name");
    name=sc.nextLine();

    System.out.println("Enter Age");
    age= sc.nextInt();

    System.out.println("Your name is" +name);
    System.out.println("Your age is" +age);

    sc.close();
}

};
