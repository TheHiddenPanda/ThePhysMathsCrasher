import java.lang.reflect.*;
import java.util.*;
import java.io.IOException;

public class physics {
    public static void Rational_and_Irrational_Numbers(Scanner s) {

    }

    public static void Compound_Interest(Scanner s) {

    }

    public static void Linear_Equations(Scanner s) {

    }

    public static void Logarithms(Scanner s) {

    }

    public static void Triangles(Scanner s) {

    }

    public static void Pythagoras_Theoram(Scanner s) {

    }

    public static void Circles(Scanner s) {

    }

    public static void Mean__Median_and_Mode(Scanner s) {

    }

    public static void Trignometrical_Ratios(Scanner s) {

    }

    public static void Distance_Formula(Scanner s) {

    }

    public static void Reflection(Scanner s) {

    }

    public static void Section_and_Mid_Point_Formula(Scanner s) {

    }

    public static void Equation_of_a_Line(Scanner s) {

    }

    public static void Area__Volume__Surface_Area_and_Perimeter(Scanner s) {

    }

    public static void Quadratic_Equations(Scanner s) {

    }

    public static void Probability(Scanner s) {

    }

    public static void main(int n,Scanner s) throws IOException, InterruptedException {
        Class thisClass = maths.class;
        Method[] methods = thisClass.getDeclaredMethods();
        if (n < methods.length && n > 0) {

        } else {
            System.out.println("Unknown number\nPlease Enter Again");

        }

    }
}
