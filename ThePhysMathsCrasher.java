import java.util.*;
class ThePhysMathsCrasher {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        System.out.println("88888888888888             8888888b. 888                     888b     d888        888   888              .d8888b.                        888                     \n" +
                "    888    888             888   Y88b888                     8888b   d8888        888   888             d88P  Y88b                       888                     \n" +
                "    888    888             888    888888                     88888b.d88888        888   888             888    888                       888                     \n" +
                "    888    88888b.  .d88b. 888   d88P88888b. 888  888.d8888b 888Y88888P888 8888b. 88888888888b. .d8888b 888       888d888 8888b. .d8888b 88888b.  .d88b. 888d888 \n" +
                "    888    888 \"88bd8P  Y8b8888888P\" 888 \"88b888  88888K     888 Y888P 888    \"88b888   888 \"88b88K     888       888P\"      \"88b88K     888 \"88bd8P  Y8b888P\"   \n" +
                "    888    888  88888888888888       888  888888  888\"Y8888b.888  Y8P  888.d888888888   888  888\"Y8888b.888    888888    .d888888\"Y8888b.888  88888888888888     \n" +
                "    888    888  888Y8b.    888       888  888Y88b 888     X88888   \"   888888  888Y88b. 888  888     X88Y88b  d88P888    888  888     X88888  888Y8b.    888     \n" +
                "    888    888  888 \"Y8888 888       888  888 \"Y88888 88888P'888       888\"Y888888 \"Y888888  888 88888P' \"Y8888P\" 888    \"Y888888 88888P'888  888 \"Y8888 888     \n" +
                "                                                  888                                                                                                            \n" +
                "                                             Y8b d88P                                                                                                            \n" +
                "                                              \"Y88P\"                                      ");
        System.out.println("=============================================================================================================================================================");
        System.out.println("Choose Your Stream:");
        System.out.println("1-Mathematics");
        System.out.println("2-Physics");
        int a = s.nextInt();
        if (a == 1) {
            System.out.println("Welcome to the Mathematics section");
        } else {
            System.out.println("Welcome to the Physics section");
        }
    }
}