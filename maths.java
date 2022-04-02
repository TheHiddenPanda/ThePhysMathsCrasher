import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Scanner;

import javax.sound.sampled.SourceDataLine;
import javax.swing.text.Caret;

public class maths {

    public static void Area__Volume__Surface_Area_and_Perimeter(Scanner s) throws IOException, InterruptedException {
        System.out.println("[1] Area of Square");
        System.out.println("[2] Area of Rectangle");
        System.out.println("[3] Area of Circle");
        System.out.println("[4] Area of Equilateral Triangle");
        System.out.println("[5] Area of Isosceles Triangle");
        System.out.println("[6] Area of Scalene Traingle");
        System.out.println("[7] Area of Right Angled Triangle");
        System.out.println("[8] Area of Rhombus");
        System.out.println("[9] Area of Parallelogram");
        System.out.println("[10] Area of Trapezium");
        System.out.println("[11] Area of Ellipse");
        try {
            int m = s.nextInt();
            if (m == 1) {
                System.out.println("Enter The Measure Of The Side");
                double sqside = s.nextDouble();
                double sqarea = Math.pow(sqside, 2.0);
                BigDecimal simplified = new BigDecimal(sqarea);
                System.out.println("The Measure Of Area:" + sqarea + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));
            } else if (m == 2) {
                System.out.println("Enter The Measure Of The Length");
                double recL = s.nextDouble();
                System.out.println("Enter The Measure Of The Breadth/Width");
                double recB = s.nextDouble();
                double recArea = recL * recB;
                BigDecimal simplified = new BigDecimal(recArea);
                System.out.println("The Measure Of The Area:" + recArea + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));
            } else if (m == 3) {
                System.out.println("Enter The Radius");
                double cRad = s.nextDouble();
                double pi = 3.14;
                double cArea = pi * cRad * cRad;
                BigDecimal simplified = new BigDecimal(cArea);
                System.out.println("The Measure Of Area:" + cArea + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));
            } else if (m == 4) {
                System.out.println("Enter The Measure Of The Side");
                double eqTS = s.nextDouble();
                double eqAr = (Math.sqrt(3.0)) / 4 * Math.pow(eqTS, 2.0);
                BigDecimal simplified = new BigDecimal(eqAr);
                System.out.println("The Measure Of Area:" + eqAr + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));
            } else if (m == 5) {
                System.out.println("Enter The Measure Of Equal Side");
                double eqS = s.nextDouble();
                System.out.println("Enter The Measure Of Base");
                double tb = s.nextDouble();
                double iscAr = 1 / 2 * tb * (Math.sqrt(Math.pow(eqS, 2.0)) - Math.pow(tb, 2.0) / 4);
                BigDecimal simplified = new BigDecimal(iscAr);
                System.out.println("The Measure Of Area:" + iscAr + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));
            } else if (m == 6) {
                System.out.println("Enter The Measure Of 1st Side:");
                double a = s.nextDouble();
                System.out.println("Enter The Measure Of 2nd Side");
                double b = s.nextDouble();
                System.out.println("Enter The Measure Of 3rd Side");
                double c = s.nextDouble();
                double sp = (a + b + c) / 2;
                double scAr = Math.sqrt(sp * (sp - a) * sp * (sp - b) * sp * (sp - c));
                BigDecimal simplified = new BigDecimal(scAr);
                System.out.println("The Measure Of Area:" + scAr + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));
            } else if (m == 7) {
                System.out.println("Enter The Measure Of Base:");
                double b = s.nextDouble();
                System.out.println("Enter The Measure Of Height");
                double h = s.nextDouble();
                double arrrea = 1 / 2 * b * h;
                BigDecimal simplified = new BigDecimal(arrrea);
                System.out.println("The Measure Of Area:" + arrrea + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));
            } else if (m == 8) {
                System.out.println("Enter The Measure Of 1st Diagonal");
                double d1 = s.nextDouble();
                System.out.println("Enter The Measure Of 2nd Diagonal");
                double d2 = s.nextDouble();
                double area = (d1 * d2) / 2;
                BigDecimal simplified = new BigDecimal(area);
                System.out.println("The Measure Of Area:" + area + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));
            } else if (m == 9) {
                System.out.println("Enter The Measure Of Base:");
                double b = s.nextDouble();
                System.out.println("Enter The Measure Of Height:");
                double h = s.nextDouble();
                double area = b * h;
                BigDecimal simplified = new BigDecimal(area);
                System.out.println("The Measure Of Area:" + area + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));
            } else if (m == 10) {
                System.out.println("Enter 1st Side");
                double a = s.nextDouble();
                System.out.println("Enter 2nd Side");
                double b = s.nextDouble();
                System.out.println("Enter The Height");
                double h = s.nextDouble();
                double area = 1 / 2 * (a + b) * h;
                BigDecimal simplified = new BigDecimal(area);
                System.out.println("The Measure Of Area:" + area + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));
            } else if (m == 11) {
                System.out.println("Enter The Distance Of x-axis");
                double x = s.nextDouble();
                System.out.println("Enter The Distance Of y-axis");
                double y = s.nextDouble();
                double pi = 3.14;
                double area = pi * x * y;
                BigDecimal simplified = new BigDecimal(area);
                System.out.println("The Measure Of Area:" + area + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));
            } else {
                Area__Volume__Surface_Area_and_Perimeter(s);
            }

        } catch (Exception e) {
            s.nextLine();
            System.out.println(e);
            Area__Volume__Surface_Area_and_Perimeter(s);
        }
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
                System.out.println("Please enter the hypotenuse");
                double hypotenuse = s.nextDouble();
                System.out.println("Please enter the other side");
                double side2 = s.nextDouble();
                double otherside = Math.sqrt(Math.pow(hypotenuse, 2) - Math.pow(side2, 2));
                BigDecimal simplified = new BigDecimal(otherside);
                System.out.println("The other side is: " + otherside + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));

            } else
                Pythagoras_Theoram(s);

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
        System.out.println("[1]Sine");
        System.out.println("[2]Cosine");
        System.out.println("[3]Tangent");
        System.out.println("[4]Cotangent");
        System.out.println("[5]Secant");
        System.out.println("[6]Cosecant");
        int x=s.nextInt();
        try {if(x==1){
            System.out.println("[1]Sine from the Sides of the triangle");
            System.out.println("[2]Sine from an angle");
            int y=s.nextInt();
            try {
                if(y==1){
            System.out.println("Enter The Perpendicular");
            int P=s.nextInt();
            System.out.println("Enter The Hypotenuse");
            int H=s.nextInt();
            int sin=P/H;
            System.out.println("Sine of the Triangle:"+sin);
        }
        else if(y==2){
            System.out.println("Enter The Angle Theta");
            double theta=s.nextInt();
            double sine=Math.sin(Math.toRadians(theta));
            System.out.println("Sine Theta:"+sine);
        }
        else{
        Trignometrical_Ratios(s);
        }
    }
    catch(Exception e){
            s.nextLine();
        System.out.println(e);
        Trignometrical_Ratios(s);
    }
}
    else if(x==1){
        System.out.println("[1]Cosine from the Sides of the triangle");
        System.out.println("[2]Cosine from an angle");
        int a=s.nextInt();
        try {
            if(a==1){
        System.out.println("Enter The Base");
        int B=s.nextInt();
        System.out.println("Enter The Hypotenuse");
        int H=s.nextInt();
        int cosine=B/H;
        System.out.println("Cosine of the Triangle:"+cosine);
    }
    else if(a==2){
        System.out.println("Enter The Angle Theta");
        double theta=s.nextInt();
        double cos=Math.cos(Math.toRadians(theta));
        System.out.println("Cosine Theta:"+cos);
    }
    else{
    Trignometrical_Ratios(s);
    }
}
catch(Exception e){
        s.nextLine();
    System.out.println(e);
    Trignometrical_Ratios(s);
}
}   else if(x==1){
    System.out.println("[1]Tangent from the Sides of the triangle");
    System.out.println("[2]Tangent from an angle");
    int b=s.nextInt();
    try {
        if(b==1){
    System.out.println("Enter The Perpendicular");
    int P=s.nextInt();
    System.out.println("Enter The Base");
    int B=s.nextInt();
    int tangent=P/B;
    System.out.println("Tangent of the Triangle:"+tangent);
}
else if(b==2){
    System.out.println("Enter The Angle Theta");
    double theta=s.nextInt();
    double tan=Math.tan(Math.toRadians(theta));
    System.out.println("Tangent Theta:"+tan);
}
else{
Trignometrical_Ratios(s);
}
}
catch(Exception e){
    s.nextLine();
System.out.println(e);
Trignometrical_Ratios(s);
}
}
else if(x==1){
    System.out.println("[1]Cotangent from the Sides of the triangle");
    System.out.println("[2]Cotangent from an angle");
    int c=s.nextInt();
    try {
        if(c==1){
    System.out.println("Enter The Perpendicular");
    int P=s.nextInt();
    System.out.println("Enter The Base");
    int B=s.nextInt();
    int cotangent=B/P;
    System.out.println("Cotangent of the Triangle:"+cotangent);
}
else if(c==2){
    System.out.println("Enter The Angle Theta");
    double theta=s.nextInt();
    double cot=Math.cos(Math.toRadians(theta))/Math.sin(Math.toRadians(theta));
    System.out.println("Cotangent Theta:"+cot);
}
else{
Trignometrical_Ratios(s);
}
}
catch(Exception e){
    s.nextLine();
System.out.println(e);
Trignometrical_Ratios(s);
}
}
else if(x==1){
    System.out.println("[1]Secant from the Sides of the triangle");
    System.out.println("[2]Secant from an angle");
    int d=s.nextInt();
    try {
        if(d==1){
    System.out.println("Enter The Hypotenuse");
    int H=s.nextInt();
    System.out.println("Enter The Base");
    int B=s.nextInt();
    int secant=H/B;
    System.out.println("Secant of the Triangle:"+secant);
}
else if(d==2){
    System.out.println("Enter The Angle Theta");
    double theta=s.nextInt();
    double sec=1/Math.cos(Math.toRadians(theta));
    System.out.println("Secant Theta:"+sec);
}
else{
Trignometrical_Ratios(s);
}
}
catch(Exception e){
    s.nextLine();
System.out.println(e);
Trignometrical_Ratios(s);
}
}
else if(x==1){
    System.out.println("[1]Cosecant from the Sides of the triangle");
    System.out.println("[2]Cosecant from an angle");
    int c=s.nextInt();
    try {
        if(c==1){
    System.out.println("Enter The Perpendicular");
    int P=s.nextInt();
    System.out.println("Enter The Hypotenuse");
    int H=s.nextInt();
    int cosecant=H/P;
    System.out.println("Cosecant of the Triangle:"+cosecant);
}
else if(c==2){
    System.out.println("Enter The Angle Theta");
    double theta=s.nextInt();
    double cosec=1/Math.sin(Math.toRadians(theta));
    System.out.println("Cotangent Theta:"+cosec);
}
else{
Trignometrical_Ratios(s);
}
}
catch(Exception e){
    s.nextLine();
System.out.println(e);
Trignometrical_Ratios(s);
}
}
        }
        catch(Exception e){
            s.nextLine();
        System.out.println(e);
        Trignometrical_Ratios(s);
        }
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
                        "Serif", '8');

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
