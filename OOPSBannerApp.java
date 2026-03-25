/**
 * OOPSBannerApp
 * Prints OOPS using methods (modular code)
 * 
 * @author Shine
 * @version 3.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        printO();
        System.out.println();
        printO();
        System.out.println();
        printP();
        System.out.println();
        printS();
    }

    // Method to print O
    public static void printO() {
        System.out.println(" ***** ");
        System.out.println("*     *");
        System.out.println("*     *");
        System.out.println("*     *");
        System.out.println(" ***** ");
    }

    // Method to print P
    public static void printP() {
        System.out.println("****** ");
        System.out.println("*     *");
        System.out.println("****** ");
        System.out.println("*      ");
        System.out.println("*      ");
    }

    // Method to print S
    public static void printS() {
        System.out.println(" ***** ");
        System.out.println("*      ");
        System.out.println(" ***** ");
        System.out.println("      *");
        System.out.println(" ***** ");
    }
}