import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Scanner;

<<<<<<< HEAD
import javax.swing.text.Caret;

public class maths {

=======
public class maths {

    static final double RADIAN_IN_DEGREES = 180 / Math.PI;

>>>>>>> main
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
<<<<<<< HEAD
        int m=s.nextInt();
        if(m==1){
            System.out.println("Enter The Measure Of The Side");
            double sqside=s.nextDouble();
            double sqarea=Math.pow(sqside,2.0);
            System.out.println("The Measure Of Area:"+sqarea);
        }
        else if(m==2){
            System.out.println("Enter The Measure Of The Length");
            double recL=s.nextDouble();
            System.out.println("Enter The Measure Of The Breadth/Width");
            double recB=s.nextDouble();
            double recArea=recL*recB;
            System.out.println("The Measure Of The Area:"+recArea);
        }
        else if(m==3){
            System.out.println("Enter The Radius");
            double cRad=s.nextDouble();
            double pi=3.14;
            double cArea=pi*cRad*cRad;
            System.out.println("The Measure Of Area:"+cArea);
        }
        else if(m==4){
            System.out.println("Enter The Measure Of The Side");
            double eqTS=s.nextDouble();
            double eqAr=(Math.sqrt(3.0))/4*Math.pow(eqTS,2.0);
            System.out.println("The Measure Of Area:"+eqAr);
        }
        else if(m==5){
            System.out.println("Enter The Measure Of Equal Side");
            double eqS=s.nextDouble();
            System.out.println("Enter The Measure Of Base");
            double tb=s.nextDouble();
            double iscAr=1/2*tb*(Math.sqrt(Math.pow(eqS,2.0))-Math.pow(tb,2.0)/4);
            System.out.println("The Measure Of Area:"+iscAr);
        }
        else if(m==6){
            System.out.println("Enter The Measure Of 1st Side:");
            double a=s.nextDouble();
            System.out.println("Enter The Measure Of 2nd Side");
            double b=s.nextDouble();
            System.out.println("Enter The Measure Of 3rd Side");
            double c=s.nextDouble();
            double sp=(a+b+c)/2;
            double scAr=Math.sqrt(sp*(sp-a)*sp*(sp-b)*sp*(sp-c));
            System.out.println("The Measure Of Area:"+scAr);
        }
        else if(m==7){
            System.out.println("Enter The Measure Of Base:");
            double b=s.nextDouble();
            System.out.println("Enter The Measure Of Height");
            double h=s.nextDouble();
            double arrrea=1/2*b*h;
            System.out.println("The Measure Of Area:"+arrrea);
        }
        else if(m==8){
            System.out.println("Enter The Measure Of 1st Diagonal");
            double d1=s.nextDouble();
            System.out.println("Enter The Measure Of 2nd Diagonal");
            double d2=s.nextDouble();
            double area=(d1*d2)/2;
            System.out.println("The Measure Of Area:"+area);
        }
        else if(m==9){
            System.out.println("Enter The Measure Of Base:");
            double b=s.nextDouble();
            System.out.println("Enter The Measure Of Height:");
            double h=s.nextDouble();
            double area=b*h;
            System.out.println("The Measure Of Area:"+area);
        }
        else if(m==10){
            System.out.println("Enter 1st Side");
            double a=s.nextDouble();
            System.out.println("Enter 2nd Side");
            double b=s.nextDouble();
            System.out.println("Enter The Height");
            double h=s.nextDouble();
            double area=1/2*(a+b)*h;
            System.out.println("The Measure Of Area:"+area);
        }
        else{
            System.out.println("Enter The Distance Of x-axis");
            double x=s.nextDouble();
            System.out.println("Enter The Distance Of y-axis");
            double y=s.nextDouble();
            double pi=3.14;
            double area=pi*x*y;
            System.out.println("The Measure Of Area:"+area);
=======
        BigDecimal simplified;
        double b, h, area;
        try {
            int m = s.nextInt();
            switch (m) {
                case 1:
                    System.out.println("Enter The Measure Of The Side");
                    double sqside = s.nextDouble();
                    double sqarea = Math.pow(sqside, 2.0);
                    simplified = BigDecimal.valueOf(sqarea);
                    System.out.println("The Measure Of Area:" + sqarea + "\nAccurate to 2 decimal places: "
                            + simplified.setScale(2, RoundingMode.HALF_EVEN));
                    break;
                case 2:
                    System.out.println("Enter The Measure Of The Length");
                    double recL = s.nextDouble();
                    System.out.println("Enter The Measure Of The Breadth/Width");
                    double recB = s.nextDouble();
                    double recArea = recL * recB;
                    simplified = BigDecimal.valueOf(recArea);
                    System.out.println("The Measure Of The Area:" + recArea + "\nAccurate to 2 decimal places: "
                            + simplified.setScale(2, RoundingMode.HALF_EVEN));
                    break;
                case 3:
                    System.out.println("Enter The Radius");
                    double cRad = s.nextDouble();
                    double cArea = Math.PI * cRad * cRad;
                    simplified = BigDecimal.valueOf(cArea);
                    System.out.println("The Measure Of Area:" + cArea + "\nAccurate to 2 decimal places: "
                            + simplified.setScale(2, RoundingMode.HALF_EVEN));
                    break;
                case 4:
                    System.out.println("Enter The Measure Of The Side");
                    double eqTS = s.nextDouble();
                    double eqAr = (Math.sqrt(3.0)) / 4 * Math.pow(eqTS, 2.0);
                    simplified = BigDecimal.valueOf(eqAr);
                    System.out.println("The Measure Of Area:" + eqAr + "\nAccurate to 2 decimal places: "
                            + simplified.setScale(2, RoundingMode.HALF_EVEN));
                    break;
                case 5:
                    System.out.println("Enter The Measure Of Equal Side");
                    double eqS = s.nextDouble();
                    System.out.println("Enter The Measure Of Base");
                    double tb = s.nextDouble();
                    double iscAr = 1 / 2 * tb * (Math.sqrt(Math.pow(eqS, 2.0)) - Math.pow(tb, 2.0) / 4);
                    simplified = BigDecimal.valueOf(iscAr);
                    System.out.println("The Measure Of Area:" + iscAr + "\nAccurate to 2 decimal places: "
                            + simplified.setScale(2, RoundingMode.HALF_EVEN));
                    break;
                case 6:
                    System.out.println("Enter The Measure Of 1st Side:");
                    double side1 = s.nextDouble();
                    System.out.println("Enter The Measure Of 2nd Side");
                    double side2 = s.nextDouble();
                    System.out.println("Enter The Measure Of 3rd Side");
                    double side3 = s.nextDouble();
                    double sp = (side1 + side2 + side3) / 2;
                    double scAr = Math.sqrt(sp * (sp - side1) * sp * (sp - side2) * sp * (sp - side3));
                    simplified = BigDecimal.valueOf(scAr);
                    System.out.println("The Measure Of Area:" + scAr + "\nAccurate to 2 decimal places: "
                            + simplified.setScale(2, RoundingMode.HALF_EVEN));
                    break;
                case 7:
                    System.out.println("Enter The Measure Of Base:");
                    b = s.nextDouble();
                    System.out.println("Enter The Measure Of Height");
                    h = s.nextDouble();
                    double arrrea = 1 / 2 * b * h;
                    simplified = BigDecimal.valueOf(arrrea);
                    System.out.println("The Measure Of Area:" + arrrea + "\nAccurate to 2 decimal places: "
                            + simplified.setScale(2, RoundingMode.HALF_EVEN));
                    break;
                case 8:
                    System.out.println("Enter The Measure Of 1st Diagonal");
                    double d1 = s.nextDouble();
                    System.out.println("Enter The Measure Of 2nd Diagonal");
                    double d2 = s.nextDouble();
                    area = (d1 * d2) / 2;
                    simplified = BigDecimal.valueOf(area);
                    System.out.println("The Measure Of Area:" + area + "\nAccurate to 2 decimal places: "
                            + simplified.setScale(2, RoundingMode.HALF_EVEN));
                    break;
                case 9:
                    System.out.println("Enter The Measure Of Base:");
                    b = s.nextDouble();
                    System.out.println("Enter The Measure Of Height:");
                    h = s.nextDouble();
                    area = b * h;
                    simplified = BigDecimal.valueOf(area);
                    System.out.println("The Measure Of Area:" + area + "\nAccurate to 2 decimal places: "
                            + simplified.setScale(2, RoundingMode.HALF_EVEN));
                    break;
                case 10:
                    System.out.println("Enter 1st Side");
                    double a = s.nextDouble();
                    System.out.println("Enter 2nd Side");
                    b = s.nextDouble();
                    System.out.println("Enter The Height");
                    h = s.nextDouble();
                    area = 1 / 2 * (a + b) * h;
                    simplified = BigDecimal.valueOf(area);
                    System.out.println("The Measure Of Area:" + area + "\nAccurate to 2 decimal places: "
                            + simplified.setScale(2, RoundingMode.HALF_EVEN));
                    break;
                case 11:
                    System.out.println("Enter The Distance Of x-axis");
                    double x = s.nextDouble();
                    System.out.println("Enter The Distance Of y-axis");
                    double y = s.nextDouble();
                    area = Math.PI * x * y;
                    simplified = BigDecimal.valueOf(area);
                    System.out.println("The Measure Of Area:" + area + "\nAccurate to 2 decimal places: "
                            + simplified.setScale(2, RoundingMode.HALF_EVEN));
                    break;
                default:
                    Area__Volume__Surface_Area_and_Perimeter(s);
            }
        } catch (Exception e) {
            s.nextLine();
            System.out.println(e);
            Area__Volume__Surface_Area_and_Perimeter(s);
>>>>>>> main
        }
    }

    public static void Circles(Scanner s) throws IOException, InterruptedException {
        System.out.println("g");

    }

    public static void Compound_Interest(Scanner s) throws IOException, InterruptedException {
<<<<<<< HEAD
        System.out.println("b");
    }

    public static void Distance_Formula(Scanner s) throws IOException, InterruptedException {
        System.out.println("k");

    }

    public static void Equation_of_a_Line(Scanner s) throws IOException, InterruptedException {
        System.out.println("p");

=======
        System.out.println("Enter The Principle");
        double P=s.nextDouble();
        System.out.println("Enter The Rate");
        double R=s.nextDouble();
        System.out.println("Enter The Time (In Months)");
        double T=s.nextDouble();
        double x=(1+R/100);
        double Amount=P*Math.pow(x,T);
        double CI=Amount-P;
        BigDecimal simplified=new BigDecimal(Amount);
        BigDecimal simplified1=new BigDecimal(CI);
        System.out.println("The Amount which the user would have to pay at the end of"+" "+T+" "+ "months , is:"+simplified.setScale(2,RoundingMode.HALF_EVEN));
        System.out.println("The Compound Interest for the same would be:"+"  "+simplified1.setScale(2,RoundingMode.HALF_EVEN));
    }

    public static void Distance_Formula(Scanner s) throws IOException, InterruptedException {
        System.out.println("Enter The Value Of x1");
        double x1=s.nextDouble();
        System.out.println("Enter The Value Of y1");
        double y1=s.nextDouble();
        System.out.println("Enter The Value Of x2");
        double x2=s.nextDouble();
        System.out.println("Enter The Value Of y2");
        double y2=s.nextDouble();
        double bruh=Math.pow(y2-y1,2);
        double bruhh=Math.pow(x2-x1,2);
        double Distance=Math.sqrt(bruh+bruhh);
        System.out.println("The Distance from point A to B is:"+" "+Distance+" "+"Units");
    }

    public static void Equation_of_a_Line(Scanner s) throws IOException, InterruptedException {
        System.out.println("[1]Check If the point lies on the equation or not");
        System.out.println("[2]Calculate Slope/Inclination");
        System.out.println("[3]Calculate Equation of a line");
        int choice=s.nextInt();
        try{
            if(choice==1){
                System.out.println("Please Enter The Equation");
            }
            else if(choice==2){
                System.out.println("[1]Calculate Slope");
                System.out.println("[2]Calculate Inclination");
                int choise=s.nextInt();
                try{
                    if(choise==1){
                    System.out.println("[1]Slope From Angle");
                    System.out.println("[2]Slope From Co-ordinates");
                    int x=s.nextInt();
                    try {
                     if(x==1){
                      System.out.println("Enter The Angle theta");
                      double theta=s.nextDouble();
                      double Slope=Math.tan(theta);
                      System.out.println("The Slope Of The Angle"+" "+theta+" "+"is:"+" "+Slope);
                }
                else if(x==2){
                    System.out.println("Enter The Value Of x1:");
                    int x1=s.nextInt();
                    System.out.println("Enter The Value of y1:");
                    int y1=s.nextInt();
                    System.out.println("Enter The Value of x2:");
                    int x2=s.nextInt();
                    System.out.println("Enter The Value of y2:");
                    int y2=s.nextInt();
                    double slope=(y2-y1)/(x2-x1);
                    System.out.println("Slope Of The Following Line:"+" "+slope);
                }
                else{
                    Equation_of_a_Line(s);
                }
            }
            catch(Exception e){
                s.nextLine();
                System.out.println(e);
                Equation_of_a_Line(s);
            }
            }
                else if(choise==2){
                    System.out.println("Enter the Slope");
                    double sl=s.nextDouble();
                    double slpe=sl*RADIAN_IN_DEGREES;
                    System.out.println("The Inclination Will Be:"+" "+slpe);
                }
                else{
                    Equation_of_a_Line(s);
                }
            }
            catch(Exception ex){
                s.nextLine();
                System.out.println(ex);
                Equation_of_a_Line(s);
            }
            }
            else if(choice==3){
                System.out.println("Enter The Value Of x1:");
                    int x1=s.nextInt();
                    System.out.println("Enter The Value of y1:");
                    int y1=s.nextInt();
                    System.out.println("Enter The Value of x2:");
                    int x2=s.nextInt();
                    System.out.println("Enter The Value of y2:");
                    int y2=s.nextInt();
                    CreateLineEquation.Coordinate c1=new CreateLineEquation.Coordinate(x1, y1);
                    CreateLineEquation.Coordinate c2=new CreateLineEquation.Coordinate(x2, y2);
                    CreateLineEquation.createEquation(c1, c2);
            }
            else{
                Equation_of_a_Line(s);
            }
        }
        catch(Exception e){
            s.nextLine();
            System.out.println(e);
            Equation_of_a_Line(s);
        }
>>>>>>> main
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
<<<<<<< HEAD
                BigDecimal simplified = new BigDecimal(hypotenuse);
                System.out.println("The Hypotenuse is: " + hypotenuse + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));
            } else if (option == 2) {

            } else {
                Pythagoras_Theoram(s);
            }
=======
                BigDecimal simplified = BigDecimal.valueOf(hypotenuse);
                System.out.println("The Hypotenuse is: " + hypotenuse + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));
            } else if (option == 2) {
                System.out.println("Please enter the hypotenuse");
                double hypotenuse = s.nextDouble();
                System.out.println("Please enter the other side");
                double side2 = s.nextDouble();
                double otherside = Math.sqrt(Math.pow(hypotenuse, 2) - Math.pow(side2, 2));
                BigDecimal simplified = BigDecimal.valueOf(otherside);
                System.out.println("The other side is: " + otherside + "\nAccurate to 2 decimal places: "
                        + simplified.setScale(2, RoundingMode.HALF_EVEN));

            } else
                Pythagoras_Theoram(s);

>>>>>>> main
        } catch (Exception e) {
            s.nextLine();
            System.out.println(e);
            Pythagoras_Theoram(s);
        }
    }

    public static void Quadratic_Equations(Scanner s) throws IOException, InterruptedException {
<<<<<<< HEAD
        System.out.println("r");
=======
        System.out.print("Enter the value of a: ");  
        double a = s.nextDouble();  
        System.out.print("Enter the value of b: ");  
        double b = s.nextDouble();  
        System.out.print("Enter the value of c: ");  
        double c = s.nextDouble();  
        double d= b * b - 4.0 * a * c;  
        if (d> 0.0)   
        {  
        double r1 = (-b + Math.pow(d, 0.5)) / (2.0 * a);  
        double r2 = (-b - Math.pow(d, 0.5)) / (2.0 * a);
        BigDecimal simplified = BigDecimal.valueOf(r1);
        BigDecimal simplified2 = BigDecimal.valueOf(r2);  
        System.out.println("The roots are " + r1 + "," + r2 +"\nAccurate to 2 decimal places: "+simplified.setScale(2,RoundingMode.HALF_EVEN)+ "," +simplified2.setScale(2,RoundingMode.HALF_EVEN));  
        }   
        else if (d == 0.0)   
        {  
        double r1 = -b / (2.0 * a);
        BigDecimal simplified = BigDecimal.valueOf(r1); 
        System.out.println("The root is " + r1 +"\nAccurate to 2 decimal places:" +simplified.setScale(2,RoundingMode.HALF_EVEN));  
        }   
        else   
        {      
        System.out.println("Roots are not real.");  
        }
>>>>>>> main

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
<<<<<<< HEAD
        System.out.println("j");

=======
        String[] types = { "Sine", "Cosine", "Tangent", "Cotangent", "Secant", "Cosecant" };
        for (int i = 0; i < types.length; i++) {
            System.out.println("[" + (i + 1) + "]" + types[i]);
        }
        int x = s.nextInt() - 1;
        try {
            String type = types[x];
            System.out.println("[1]" + type + " from the Sides of the triangle");
            System.out.println("[2]" + type + " from an angle");
            int y = s.nextInt();
            double side, otherSide = 0, theta = 0, output = 0;
            if (y == 1) {
                if (x != 2 && x != 1)
                    System.out.println("Enter Hypotenuse");
                else
                    System.out.println("Enter Perpendicular");
                side = s.nextDouble();
                System.out.println("Enter the other side");
                otherSide = s.nextDouble();
                if (x != 2 && x != 1)
                    helpers.hypotenuseBigger(side, otherSide);
                double angle = 0;
                if (x == 0 || x == 1)
                    output = otherSide / side; // Sin/cos, Perpendicular/Base divided by hypotenuse
                else if (x == 4 || x == 5)
                    output = side / otherSide; // Cosec/Sec, Hypotenuse divided by base/perpendicular
                else if (x == 2)
                    output = side / otherSide; // Tan, Perpendicular divided by base
                else if (x == 3)
                    output = otherSide / side; // Cot, Base divided by perpendicular

                if (x == 0 || x == 5)
                    angle = Math.asin(output) * RADIAN_IN_DEGREES;
                else if (x == 1 || x == 4)
                    angle = Math.acos(output) * RADIAN_IN_DEGREES;
                else if (x == 2 || x == 3)
                    angle = Math.atan(output) * RADIAN_IN_DEGREES;
                System.out.println(type + " of the Triangle:" + output);
                System.out.println("Angle at which the value of " + type + " is that is: " + angle);

            } else if (y == 2) {
                System.out.println("Enter The Angle Theta");
                theta = s.nextInt();
                switch (x) {
                    case 0:
                        output = Math.sin(Math.toRadians(theta));
                        break;
                    case 1:
                        output = Math.cos(Math.toRadians(theta));
                        break;
                    case 2:
                        output = Math.tan(Math.toRadians(theta));
                        break;
                    case 3:
                        output = 1 / Math.tan(Math.toRadians(theta));
                        break;
                    case 4:
                        output = 1 / Math.cos(Math.toRadians(theta));
                        break;
                    case 5:
                        output = 1 / Math.sin(Math.toRadians(theta));
                        break;
                }
                System.out.println(type + " theta: " + output);
            } else {
                Trignometrical_Ratios(s);
            }
        } catch (Exception e) {
            s.nextLine();
            System.out.println(e);
            Trignometrical_Ratios(s);
        }
>>>>>>> main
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
<<<<<<< HEAD
        
=======

>>>>>>> main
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
<<<<<<< HEAD
                        ASCIIArtGenerator.ASCIIArtFont.ART_FONT_SERIF, '8');
=======
                        "Serif", '8');
>>>>>>> main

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
