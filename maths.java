import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Scanner;

public class maths {

    public static void Area__Volume__Surface_Area_and_Perimeter() {
        System.out.println("q");
    }

    public static void Circles() {
        System.out.println("g");

    }

    public static void Compound_Interest() {
        System.out.println("b");
    }

    public static void Distance_Formula() {
        System.out.println("k");

    }

    public static void Equation_of_a_Line() {
        System.out.println("p");

    }

    public static void Linear_Equations() {
        System.out.println("c");

    }

    public static void Logarithms() {
        System.out.println("d");

    }

    public static void Mean__Median_and_Mode() {
        System.out.println("h");

    }

    public static void Probability() {
        System.out.println("s");

    }

    public static void Pythagoras_Theoram() {
        System.out.println("f");

    }

    public static void Quadratic_Equations() {
        System.out.println("r");

    }

    public static void Rational_and_Irrational_Numbers() {
        System.out.println("a");
    }

    public static void Reflection() {
        System.out.println("l");

    }

    public static void Triangles() {
        System.out.println("e");

    }

    public static void Trignometrical_Ratios() {
        System.out.println("j");

    }

    public static void Section_and_Mid_Point_Formula() {
        System.out.println("o");

    }

    public static void main(int n, Scanner s) throws IOException, InterruptedException {
        n = n - 1;
        maths obj = new maths();
        Class<?> classObj = obj.getClass();
        Method[] methods = classObj.getDeclaredMethods();
        String[] methodNames = new String[methods.length];
        int i = 0;
        for (Method m : methods) {
            methodNames[i] = m.getName();
            i++;
        }
        Arrays.sort(methodNames);

        if (n < methods.length && n >= 0) {
            try {
                if ("main".equals(methodNames[n])) {
                    System.out.println(n);
                    ThePhysMathsCrasher.mathematics(s, true);
                    return;
                }
                Method m = classObj.getDeclaredMethod(methodNames[n]);
                m.invoke(obj);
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
