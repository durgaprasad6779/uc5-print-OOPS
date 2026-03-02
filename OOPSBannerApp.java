/**
 * OOPSBannerApp
 *
 * This class prints the word "OOPS" in a 7-line banner format
 * using asterisks (*) and spaces.
 */
public class OOPSBannerApp {

    /**
     * The main method serves as the entry point of the application.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args) {

        // Each letter is 9 characters wide and 7 lines tall

        String line1 = "  *****   " + "   *****  " + " ********" + "  *****  ";
        String line2 = " *       *" + " *       *" + " *       *" + " *       *";
        String line3 = " *       *" + " *       *" + " *       *" + " *        ";
        String line4 = " *       *" + " *       *" + " ********" + "  *****  ";
        String line5 = " *       *" + " *       *" + " *        " + "        * ";
        String line6 = " *       *" + " *       *" + " *        " + "*       * ";
        String line7 = "  *****   " + "   *****  " + " *        " + "  *****  ";

        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line3);
        System.out.println(line4);
        System.out.println(line5);
        System.out.println(line6);
        System.out.println(line7);
    }
}