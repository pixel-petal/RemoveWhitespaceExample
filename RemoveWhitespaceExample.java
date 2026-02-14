import java.util.Scanner;
public class RemoveWhitespaceExample{
    public static void main(String[] args) {
        String text = "  Java \t is \n fun ";
        System.out.println("Original string: ***" + text + "***");

        
        String noSpaces = text.replaceAll("\\s+", "");

    

        System.out.println("After removing whitespaces: ***" + noSpaces + "***");
    }
}
