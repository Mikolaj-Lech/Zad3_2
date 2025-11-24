import java.util.Scanner;
public class Main {
  public static void main(String[] args) 
  {
    Scanner scan= new Scanner(System.in);
    String text;
    System.out.println("Enter a text:");
    text=scan.nextLine();
    String newText="";
    for(int i=0;i<text.length();i++)
      {
        char c=text.charAt(i);
        if(Character.isUpperCase(c))
        {
          newText+=Character.toLowerCase(c);
        }
        else if(Character.isLowerCase(c))
        {
          newText+=Character.toUpperCase(c);
        }
        else
        {
          newText+=c;
        }
      }
    System.out.println("New text is: "+newText);
  }
}