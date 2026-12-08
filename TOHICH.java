 import java.util.Random;
 import java.util.Scanner;
 public class TOHICH {
 public  static void main(String [] args) {
    Scanner scan = new Scanner(System.in) ;
Random rand = new Random() ;
int x = rand.nextInt(100) + 1;
int number = 0;
while (x != number ) {
     System.out.print("вудите любое число:") ;
     number = scan.nextInt();
 if (x > number ) {
System.out.print(" загаданое число больше сказаного ") ;
}else if ( x < number ) {
    System.out.print(" загаданое число меньше сказаного ");
} else { 
System.out.print(" поздравляю вы угадали ");
}
}
}
}

    


