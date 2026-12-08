import java.util.Random ;
import java.util.Scanner;
public class Game {
public static void main (String [] args ) {
    Scanner scan =  new Scanner(System.in) ;
    Random rand =  new Random() ;
    int x = rand.nextInt (100) + 1 ;
    int number = 0;
    int count = 0;
    
    while (x != number)  {
        System.out.println("видите любое число ");
        number = scan.nextInt();
        count++ ;
        if (x > number && count < 6 )  {
            System.out.println(" загаданое чесло больше сказанного ");


        } else if  (x < number ) {
            System.out.println(" загаданое чесло меньше сказаного") ;
        } else   {
            System.out.println( " поздравляю вы угадали");
} if  (count == 6 && x != number )  {
    System.out.println("зaкончились попытки ");

}
}
}
}