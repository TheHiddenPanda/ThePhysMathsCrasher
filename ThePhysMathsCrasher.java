<<<<<<< HEAD
import java.util.*;
import java.lang.reflect.*;
import java.io.IOException;

public class ThePhysMathsCrasher {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner s = new Scanner(System.in);
        helpers.clearScreen();
        System.out.println(
                "88888888888888             8888888b. 888                     888b     d888        888   888              .d8888b.                        888                     \n"
                        +
                        "    888    888             888   Y88b888                     8888b   d8888        888   888             d88P  Y88b                       888                     \n"
                        +
                        "    888    888             888    888888                     88888b.d88888        888   888             888    888                       888                     \n"
                        +
                        "    888    88888b.  .d88b. 888   d88P88888b. 888  888.d8888b 888Y88888P888 8888b. 88888888888b. .d8888b 888       888d888 8888b. .d8888b 88888b.  .d88b. 888d888 \n"
                        +
                        "    888    888 \"88bd8P  Y8b8888888P\" 888 \"88b888  88888K     888 Y888P 888    \"88b888   888 \"88b88K     888       888P\"      \"88b88K     888 \"88bd8P  Y8b888P\"   \n"
                        +
                        "    888    888  88888888888888       888  888888  888\"Y8888b.888  Y8P  888.d888888888   888  888\"Y8888b.888    888888    .d888888\"Y8888b.888  88888888888888     \n"
                        +
                        "    888    888  888Y8b.    888       888  888Y88b 888     X88888   \"   888888  888Y88b. 888  888     X88Y88b  d88P888    888  888     X88888  888Y8b.    888     \n"
                        +
                        "    888    888  888 \"Y8888 888       888  888 \"Y88888 88888P'888       888\"Y888888 \"Y888888  888 88888P' \"Y8888P\" 888    \"Y888888 88888P'888  888 \"Y8888 888     \n"
                        +
                        "                                                  888                                                                                                            \n"
                        +
                        "                                             Y8b d88P                                                                                                            \n"
                        +
                        "                                              \"Y88P\"                                      ");

        System.out.println(helpers.getString('=', 157));

        System.out.println("Choose Your Stream:");
        System.out.println("[01] Mathematics");
        System.out.println("[02]-Physics");
        System.out.println(helpers.getString('=', 157));
        try {
            int subject = s.nextInt();
            if (subject == 1) {
                mathematics(s, false);
                System.out.println("\nPlease press any key to restart");
                s.next();
                main(args);
            } else if (subject == 2) {
                physics(s, false);
                System.out.println("\nPlease press any key to restart");
                s.next();
                main(args);
            } else {
                main(args);
            }
        } catch (Exception e) {
            System.out.println(e);
            main(args);
        }
    }

    public static void mathematics(Scanner s, boolean unknown) throws IOException, InterruptedException {
        helpers.clearScreen();
        System.out.println(
                "##     ##    ###    ######## ##     ## ######## ##     ##    ###    ######## ####  ######   ######  \n"
                        +
                        "###   ###   ## ##      ##    ##     ## ##       ###   ###   ## ##      ##     ##  ##    ## ##    ## \n"
                        +
                        "#### ####  ##   ##     ##    ##     ## ##       #### ####  ##   ##     ##     ##  ##       ##       \n"
                        +
                        "## ### ## ##     ##    ##    ######### ######   ## ### ## ##     ##    ##     ##  ##        ######  \n"
                        +
                        "##     ## #########    ##    ##     ## ##       ##     ## #########    ##     ##  ##             ## \n"
                        +
                        "##     ## ##     ##    ##    ##     ## ##       ##     ## ##     ##    ##     ##  ##    ## ##    ## \n"
                        +
                        "##     ## ##     ##    ##    ##     ## ######## ##     ## ##     ##    ##    ####  ######   ######  ");
        System.out.println(helpers.getString('=', 157));
        System.out.println("Choose Your Topic");
        System.out.println(helpers.getString('=', 157));
        Class mathsClass = maths.class;
        Method[] methods = mathsClass.getDeclaredMethods();
        String[] methodNames = new String[methods.length];
        int i = 0;
        for (Method m : methods) {
            methodNames[i] = m.getName();
            i++;
        }
        Arrays.sort(methodNames);
        i = 0;
        for (String name : methodNames) {
            if (name.equals("main"))
                continue;
            name = String.join(" , ", name.split("__"));
            name = String.join(" ", name.split("_"));

            System.out.println("[" + (i + 1) + "] " + name);
            i++;
        }
        System.out.println(helpers.getString('=', 157));
        if (unknown)
            System.out.println("Unknown number. Please try again");

        try {
            int b = s.nextInt();
            maths.main(b, s);
        } catch (Exception e) {
            System.out.println(e);
            mathematics(s, true);
        }
    }

    public static void physics(Scanner s, boolean unknown) throws IOException, InterruptedException {
        helpers.clearScreen();
        System.out.println(
                "                                                                                                                         \n"
                        +
                        "                                                                                                                         \n"
                        +
                        "PPPPPPPPPPPPPPPPP   hhhhhhh                                                   iiii                                       \n"
                        +
                        "P::::::::::::::::P  h:::::h                                                  i::::i                                      \n"
                        +
                        "P::::::PPPPPP:::::P h:::::h                                                   iiii                                       \n"
                        +
                        "PP:::::P     P:::::Ph:::::h                                                                                              \n"
                        +
                        "  P::::P     P:::::P h::::h hhhhh   yyyyyyy           yyyyyyy  ssssssssss   iiiiiii     cccccccccccccccc    ssssssssss   \n"
                        +
                        "  P::::P     P:::::P h::::hh:::::hhh y:::::y         y:::::y ss::::::::::s  i:::::i   cc:::::::::::::::c  ss::::::::::s  \n"
                        +
                        "  P::::PPPPPP:::::P  h::::::::::::::hhy:::::y       y:::::yss:::::::::::::s  i::::i  c:::::::::::::::::css:::::::::::::s \n"
                        +
                        "  P:::::::::::::PP   h:::::::hhh::::::hy:::::y     y:::::y s::::::ssss:::::s i::::i c:::::::cccccc:::::cs::::::ssss:::::s\n"
                        +
                        "  P::::PPPPPPPPP     h::::::h   h::::::hy:::::y   y:::::y   s:::::s  ssssss  i::::i c::::::c     ccccccc s:::::s  ssssss \n"
                        +
                        "  P::::P             h:::::h     h:::::h y:::::y y:::::y      s::::::s       i::::i c:::::c                s::::::s      \n"
                        +
                        "  P::::P             h:::::h     h:::::h  y:::::y:::::y          s::::::s    i::::i c:::::c                   s::::::s   \n"
                        +
                        "  P::::P             h:::::h     h:::::h   y:::::::::y     ssssss   s:::::s  i::::i c::::::c     cccccccssssss   s:::::s \n"
                        +
                        "PP::::::PP           h:::::h     h:::::h    y:::::::y      s:::::ssss::::::si::::::ic:::::::cccccc:::::cs:::::ssss::::::s\n"
                        +
                        "P::::::::P           h:::::h     h:::::h     y:::::y       s::::::::::::::s i::::::i c:::::::::::::::::cs::::::::::::::s \n"
                        +
                        "P::::::::P           h:::::h     h:::::h    y:::::y         s:::::::::::ss  i::::::i  cc:::::::::::::::c s:::::::::::ss  \n"
                        +
                        "PPPPPPPPPP           hhhhhhh     hhhhhhh   y:::::y           sssssssssss    iiiiiiii    cccccccccccccccc  sssssssssss    \n"
                        +
                        "                                          y:::::y                                                                        \n"
                        +
                        "                                         y:::::y                                                                         \n"
                        +
                        "                                        y:::::y                                                                          \n"
                        +
                        "                                       y:::::y                                                                           \n"
                        +
                        "                                      yyyyyyy                                                                            \n"
                        +
                        "                                                                                                      ");
        System.out.println(helpers.getString('=', 157));
        System.out.println("Choose Your Topic");
        System.out.println(helpers.getString('=', 157));
        Class physicsClass = physics.class;
        Method[] methods = physicsClass.getDeclaredMethods();
        String[] methodNames = new String[methods.length - 1];
        int i = 0;
        for (Method m : methods) {
            methodNames[i] = m.getName();
            System.out.println(m.getName());
            i++;
        }
        Arrays.sort(methodNames);
        i = 0;
        for (String name : methodNames) {
            if (name.equals("main"))
                continue;
            name = String.join(" , ", name.split("__"));
            name = String.join(" ", name.split("_"));

            System.out.println("[" + (i + 1) + "] " + name);
            i++;
        }
        System.out.println(helpers.getString('=', 157));
        if (unknown)
            System.out.println("Unknown number. Please try again");

        try {
            int b = s.nextInt();
            physics.main(b, s);
        } catch (Exception e) {
            s.nextLine();
            physics(s, true);
        }
    }

=======
import java.util.*;
import java.lang.reflect.*;
import java.io.IOException;

public class ThePhysMathsCrasher {
    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner s = new Scanner(System.in);
        helpers.clearScreen();
        helpers.colour();
        System.out.println("This is the Current Terminal Colour");
        System.out.println("Would you Like to Change the Terminal Colour?(Y/N)");
                        char x=s.next().charAt(0);
                        char y=Character.toLowerCase(x);
                        char colorInputX=' ';
                           try{
                            if(y=='y'){
                            System.out.println("0 = Black       8 = Gray"+
                            "\n1 = Blue        9 = Light Blue"+
                            "\n2 = Green       A = Light Green"+
                            "\n3 = Aqua        B = Light Aqua"+
                            "\n4 = Red         C = Light Red"+
                            "\n5 = Purple      D = Light Purple"+
                            "\n6 = Yellow      E = Light Yellow"+
                            "\n7 = White       F = Bright White");
                            colorInputX=s.next().charAt(0);
                            helpers.coloured(colorInputX);
                        }
                          else if(y=='n'){
                              System.out.println("As you Wish :D ");
                          }
                          else{
                              System.out.println("Invalid Input , Please Try Again");
                              main(args);
                          }
                        }
                        catch(Exception ex){
                            System.out.println(ex);
                            main(args);
                        }
                          helpers.clearScreen();
        System.out.println(
                "88888888888888             8888888b. 888                     888b     d888        888   888              .d8888b.                        888                     \n"
                        +
                        "    888    888             888   Y88b888                     8888b   d8888        888   888             d88P  Y88b                       888                     \n"
                        +
                        "    888    888             888    888888                     88888b.d88888        888   888             888    888                       888                     \n"
                        +
                        "    888    88888b.  .d88b. 888   d88P88888b. 888  888.d8888b 888Y88888P888 8888b. 88888888888b. .d8888b 888       888d888 8888b. .d8888b 88888b.  .d88b. 888d888 \n"
                        +
                        "    888    888 \"88bd8P  Y8b8888888P\" 888 \"88b888  88888K     888 Y888P 888    \"88b888   888 \"88b88K     888       888P\"      \"88b88K     888 \"88bd8P  Y8b888P\"   \n"
                        +
                        "    888    888  88888888888888       888  888888  888\"Y8888b.888  Y8P  888.d888888888   888  888\"Y8888b.888    888888    .d888888\"Y8888b.888  88888888888888     \n"
                        +
                        "    888    888  888Y8b.    888       888  888Y88b 888     X88888   \"   888888  888Y88b. 888  888     X88Y88b  d88P888    888  888     X88888  888Y8b.    888     \n"
                        +
                        "    888    888  888 \"Y8888 888       888  888 \"Y88888 88888P'888       888\"Y888888 \"Y888888  888 88888P' \"Y8888P\" 888    \"Y888888 88888P'888  888 \"Y8888 888     \n"
                        +
                        "                                                  888                                                                                                            \n"
                        +
                        "                                             Y8b d88P                                                                                                            \n"
                        +
                        "                                              \"Y88P\"                                      ");

        System.out.println(helpers.getString('=', 157));
        System.out.println("Choose Your Stream:");
        System.out.println("[01] Mathematics");
        System.out.println("[02]-Physics");
        System.out.println(helpers.getString('=', 157));
        try {
            int subject = s.nextInt();
            if (subject == 1) {
                mathematics(s, false);
                System.out.println("\nPlease press any key to restart");
                s.next();
                main(args);
            } else if (subject == 2) {
                physics(s, false);
                System.out.println("\nPlease press any key to restart");
                s.next();
                main(args);
            } else {
                main(args);
            }
        } catch (Exception e) {
            System.out.println(e);
            main(args);
        }
    }

    public static void mathematics(Scanner s, boolean unknown) throws IOException, InterruptedException {
        helpers.clearScreen();
        System.out.println(
                "##     ##    ###    ######## ##     ## ######## ##     ##    ###    ######## ####  ######   ######  \n"
                        +
                        "###   ###   ## ##      ##    ##     ## ##       ###   ###   ## ##      ##     ##  ##    ## ##    ## \n"
                        +
                        "#### ####  ##   ##     ##    ##     ## ##       #### ####  ##   ##     ##     ##  ##       ##       \n"
                        +
                        "## ### ## ##     ##    ##    ######### ######   ## ### ## ##     ##    ##     ##  ##        ######  \n"
                        +
                        "##     ## #########    ##    ##     ## ##       ##     ## #########    ##     ##  ##             ## \n"
                        +
                        "##     ## ##     ##    ##    ##     ## ##       ##     ## ##     ##    ##     ##  ##    ## ##    ## \n"
                        +
                        "##     ## ##     ##    ##    ##     ## ######## ##     ## ##     ##    ##    ####  ######   ######  ");
        System.out.println(helpers.getString('=', 157));
        System.out.println("Choose Your Topic");
        System.out.println(helpers.getString('=', 157));
        Class mathsClass = maths.class;
        Method[] methods = mathsClass.getDeclaredMethods();
        String[] methodNames = new String[methods.length];
        int i = 0;
        for (Method m : methods) {
            methodNames[i] = m.getName();
            i++;
        }
        Arrays.sort(methodNames);
        i = 0;
        for (String name : methodNames) {
            if (name.equals("main"))
                continue;
            name = String.join(" , ", name.split("__"));
            name = String.join(" ", name.split("_"));

            System.out.println("[" + (i + 1) + "] " + name);
            i++;
        }
        System.out.println(helpers.getString('=', 157));
        if (unknown)
            System.out.println("Unknown number. Please try again");

        try {
            int b = s.nextInt();
            maths.main(b, s);
        } catch (Exception e) {
            System.out.println(e);
            mathematics(s, true);
        }
    }

    public static void physics(Scanner s, boolean unknown) throws IOException, InterruptedException {
        helpers.clearScreen();
        System.out.println(
                "                                                                                                                         \n"
                        +
                        "                                                                                                                         \n"
                        +
                        "PPPPPPPPPPPPPPPPP   hhhhhhh                                                   iiii                                       \n"
                        +
                        "P::::::::::::::::P  h:::::h                                                  i::::i                                      \n"
                        +
                        "P::::::PPPPPP:::::P h:::::h                                                   iiii                                       \n"
                        +
                        "PP:::::P     P:::::Ph:::::h                                                                                              \n"
                        +
                        "  P::::P     P:::::P h::::h hhhhh   yyyyyyy           yyyyyyy  ssssssssss   iiiiiii     cccccccccccccccc    ssssssssss   \n"
                        +
                        "  P::::P     P:::::P h::::hh:::::hhh y:::::y         y:::::y ss::::::::::s  i:::::i   cc:::::::::::::::c  ss::::::::::s  \n"
                        +
                        "  P::::PPPPPP:::::P  h::::::::::::::hhy:::::y       y:::::yss:::::::::::::s  i::::i  c:::::::::::::::::css:::::::::::::s \n"
                        +
                        "  P:::::::::::::PP   h:::::::hhh::::::hy:::::y     y:::::y s::::::ssss:::::s i::::i c:::::::cccccc:::::cs::::::ssss:::::s\n"
                        +
                        "  P::::PPPPPPPPP     h::::::h   h::::::hy:::::y   y:::::y   s:::::s  ssssss  i::::i c::::::c     ccccccc s:::::s  ssssss \n"
                        +
                        "  P::::P             h:::::h     h:::::h y:::::y y:::::y      s::::::s       i::::i c:::::c                s::::::s      \n"
                        +
                        "  P::::P             h:::::h     h:::::h  y:::::y:::::y          s::::::s    i::::i c:::::c                   s::::::s   \n"
                        +
                        "  P::::P             h:::::h     h:::::h   y:::::::::y     ssssss   s:::::s  i::::i c::::::c     cccccccssssss   s:::::s \n"
                        +
                        "PP::::::PP           h:::::h     h:::::h    y:::::::y      s:::::ssss::::::si::::::ic:::::::cccccc:::::cs:::::ssss::::::s\n"
                        +
                        "P::::::::P           h:::::h     h:::::h     y:::::y       s::::::::::::::s i::::::i c:::::::::::::::::cs::::::::::::::s \n"
                        +
                        "P::::::::P           h:::::h     h:::::h    y:::::y         s:::::::::::ss  i::::::i  cc:::::::::::::::c s:::::::::::ss  \n"
                        +
                        "PPPPPPPPPP           hhhhhhh     hhhhhhh   y:::::y           sssssssssss    iiiiiiii    cccccccccccccccc  sssssssssss    \n"
                        +
                        "                                          y:::::y                                                                        \n"
                        +
                        "                                         y:::::y                                                                         \n"
                        +
                        "                                        y:::::y                                                                          \n"
                        +
                        "                                       y:::::y                                                                           \n"
                        +
                        "                                      yyyyyyy                                                                            \n"
                        +
                        "                                                                                                      ");
        System.out.println(helpers.getString('=', 157));
        System.out.println("Choose Your Topic");
        System.out.println(helpers.getString('=', 157));
        Class physicsClass = physics.class;
        Method[] methods = physicsClass.getDeclaredMethods();
        String[] methodNames = new String[methods.length - 1];
        int i = 0;
        for (Method m : methods) {
            methodNames[i] = m.getName();
            System.out.println(m.getName());
            i++;
        }
        Arrays.sort(methodNames);
        i = 0;
        for (String name : methodNames) {
            if (name.equals("main"))
                continue;
            name = String.join(" , ", name.split("__"));
            name = String.join(" ", name.split("_"));

            System.out.println("[" + (i + 1) + "] " + name);
            i++;
        }
        System.out.println(helpers.getString('=', 157));
        if (unknown)
            System.out.println("Unknown number. Please try again");

        try {
            int b = s.nextInt();
            physics.main(b, s);
        } catch (Exception e) {
            s.nextLine();
            physics(s, true);
        }
    }

>>>>>>> main
}