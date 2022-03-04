public class helpers {
public static String getString(char c, int n) {
    return new String(new char[n]).replace('\0', c);
}
private helpers(){
    throw new IllegalStateException("Helper Class");
}
}