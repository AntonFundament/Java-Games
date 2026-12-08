import java.util.Random ;
import java.util.Scanner;
public class Game {
public static void main (String [] args ) {
    Scanner scan =  new Scanner(System.in) ;
    Random rand =  new Random() ;
    int x = rand.nextInt (100) + 1 ;
    int number = 0;
    int count = 0;
    
    while (x != number && count < 6 )  {
        System.out.println("Gib eine Zahl ein  ");
        number = scan.nextInt();
        count++ ;
        if (x > number )  {
            System.out.println(" Die gesuchte Zahl ist grosser als deine Zahl ");


        } else if  (x < number ) {
            System.out.println("Die gesuchte Zahl ist kleiner  ") ;
        } else   {
            System.out.println( "   Herzlichen Glueckwunsch, du hast die Zahl erraten !");
}
}
 if  (count == 6 && x != number  )  {
    System.out.println("Keine Versuche mehr!  Die gesuchte Zahl war  " + x  );
}
}
}