import java.io.IOException;
<<<<<<< HEAD
=======
import java.util.InputMismatchException;
>>>>>>> main

public class helpers {
public static String getString(char c, int n) {
    return new String(new char[n]).replace('\0', c);
}

public static void clearScreen() throws InterruptedException, IOException{
    new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
}
<<<<<<< HEAD
=======
public static void colour() throws InterruptedException, IOException{
    new ProcessBuilder("cmd", "/c", "color a").inheritIO().start().waitFor();
}
public static void coloured(char I) throws InterruptedException, IOException{
    new ProcessBuilder("cmd", "/c", "color"+" "+I).inheritIO().start().waitFor();
}

public static void hypotenuseBigger(double hypotenuse, double perpendicular) throws Exception {
    if(hypotenuse<perpendicular)
    {
         System.out.println("Hypotenuse cannot be shorter than the sides");
         throw new Exception("Hypotenuse cannot be shorter than the sides");
    }
}
>>>>>>> main

private helpers(){
    throw new IllegalStateException("Helper Class");
}
}