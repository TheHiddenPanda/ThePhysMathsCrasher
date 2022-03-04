import java.io.IOException;

public class helpers {
public static String getString(char c, int n) {
    return new String(new char[n]).replace('\0', c);
}

public static void clearScreen() throws InterruptedException, IOException{
    new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
}

private helpers(){
    throw new IllegalStateException("Helper Class");
}
}