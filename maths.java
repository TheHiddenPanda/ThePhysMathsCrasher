import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Scanner;

public class maths {

    public static void Area__Volume__Surface_Area_and_Perimeter(Scanner s) throws IOException, InterruptedException {
        System.out.println("q");
    }

    public static void Circles(Scanner s) throws IOException, InterruptedException {
        System.out.println("g");

    }

    public static void Compound_Interest(Scanner s) throws IOException, InterruptedException {
        System.out.println("b");
    }

    public static void Distance_Formula(Scanner s) throws IOException, InterruptedException {
        System.out.println("k");

    }

    public static void Equation_of_a_Line(Scanner s) throws IOException, InterruptedException {
        System.out.println("p");

    }

    public static void Linear_Equations(Scanner s) throws IOException, InterruptedException {
        System.out.println("c");

    }

    public static void Logarithms(Scanner s) throws IOException, InterruptedException {
        System.out.println("d");

    }

    public static void Mean__Median_and_Mode(Scanner s) throws IOException, InterruptedException {
        System.out.println("h");

    }

    public static void Probability(Scanner s) throws IOException, InterruptedException {
        System.out.println("s");

    }

    public static void Pythagoras_Theoram(Scanner s) throws Exception, IOException, InterruptedException {
        System.out.println("Please enter what you want to solve\n" +
                "[1] Hypotenuse\n" +
                "[2] Side");

        try {
            int option = s.nextInt();
            if (option == 1) {
                System.out.println("Please enter the first side");
                double side1 = s.nextDouble();
                System.out.println("Please enter the second side");
                double side2 = s.nextDouble();
                double hypotenuse = Math.sqrt(Math.pow(side1, 2) + Math.pow(side2, 2));
                BigDecimal simplified = new BigDecimal(hypotenuse);
                System.out.println("The Hypotenuse is: " + hypotenuse + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));
            } else if (option == 2) {

            } else {
                Pythagoras_Theoram(s);
            }
        } catch (Exception e) {
            s.nextLine();
            System.out.println(e);
            Pythagoras_Theoram(s);
        }
    }

    public static void Quadratic_Equations(Scanner s) throws IOException, InterruptedException {
        System.out.println("r");

    }

    public static void Rational_and_Irrational_Numbers(Scanner s) throws IOException, InterruptedException {
        System.out.println("a");
    }

    public static void Reflection(Scanner s) throws IOException, InterruptedException {
        System.out.println("l");

    }

    public static void Triangles(Scanner s) throws IOException, InterruptedException {
        System.out.println("e");

    }

    public static void Trignometrical_Ratios(Scanner s) throws IOException, InterruptedException {
        System.out.println("j");

    }

    public static void Section_and_Mid_Point_Formula(Scanner s) throws IOException, InterruptedException {
        System.out.println("o");

    }

    public static void main(int n, Scanner s) throws Exception, IOException, InterruptedException {
        n = n - 1;
        maths obj = new maths();
        Class<?> classObj = obj.getClass();
        Method[] methods = classObj.getDeclaredMethods();
        String[] methodNames = new String[methods.length];
        String[] formatMethodNames = new String[methods.length];
        int i = 0;
        for (Method m : methods) {
            methodNames[i] = m.getName();
            i++;
        }

        i = 0;
        Arrays.sort(methodNames);
        
        for (String name : methodNames) {
            if (name.equals("main"))
                continue;
            name = String.join(" , ", name.split("__"));
            name = String.join(" ", name.split("_"));
            formatMethodNames[i] = name;
            i++;
        }

        if (n < methods.length && n >= 0) {
            try {
                if ("main".equals(methodNames[n])) {
                    System.out.println(n);
                    ThePhysMathsCrasher.mathematics(s, true);
                    return;
                }
                Method m = classObj.getDeclaredMethod(methodNames[n], Scanner.class);
                helpers.clearScreen();
                ASCIIArtGenerator artGen = new ASCIIArtGenerator();
                artGen.printTextArt(formatMethodNames[n].toUpperCase(), 14,
                        ASCIIArtGenerator.ASCIIArtFont.ART_FONT_SERIF, '8');

                m.invoke(obj, s);
            }

            catch (InvocationTargetException | IllegalAccessException | NoSuchMethodException e) {
                System.out.println(e);
            }
        } else {
            System.out.println(n);
            ThePhysMathsCrasher.mathematics(s, true);
        }

    }
}
