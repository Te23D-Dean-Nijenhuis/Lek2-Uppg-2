import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
      String SECRET = "Svamp";

      System.out.println("gissa ordet. \nledtråd: Det finns i skogen under träd.");
      
      Scanner tb = new Scanner(System.in);
      String gissa = "qwedsf";
      int gissningar = 0;

      while(!gissa.equalsIgnoreCase(SECRET))
      {
        gissa = tb.nextLine();
        if(!gissa.equalsIgnoreCase(SECRET)){
          System.out.println("fel");
          gissningar++;
        } else {
          gissningar++;
          System.out.println("grattis det tog dig "+ gissningar + " fösök!");
        }
      }
      tb.close();

    }
}
