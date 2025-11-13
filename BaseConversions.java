import java.util.Scanner;

public class BaseConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String continueConversion = "yes"; // To control whether the loop continues or stops

        while (continueConversion.equalsIgnoreCase("yes")) {
            System.out.println("Enter Your Original Base");
            int ogBase = sc.nextInt();
            
            if (ogBase < 2 || ogBase > 16) {
                System.out.println("Please try again and enter a base between 2 and 16");
                continue;
            }

            System.out.println("Enter Your Number");
            String userNum = sc.next();  // String for accepting chars for bases > 10

            // Validate the input number with the original base
            if (!isValidInBase(userNum, ogBase)) {
                System.out.println("Invalid number \"" + userNum + "\" for base " + ogBase);
                continue;
            }
            
            System.out.println("Enter Your New Target Base");
            int targBase = sc.nextInt();
            
            if (targBase < 2 || targBase > 16) {
                System.out.println("Please try again and enter a base between 2 and 16");
                continue;
            }

            if (ogBase > 10) {
                if (targBase > 10) {
                    int decimalValue = elevenPlusToDecimal(userNum, ogBase);
                    String result = decimalToElevenPlus(decimalValue, targBase);
                    System.out.println("[" + userNum + "] (base [" + ogBase + "]) = [" + result + "] (base [" + targBase + "])");
                } else {
                    int decimalValue = elevenPlusToDecimal(userNum, ogBase);
                    int result = decimalToAnyBase(decimalValue, targBase);
                    System.out.println("[" + userNum + "] (base [" + ogBase + "]) = [" + result + "] (base [" + targBase + "])");
                }
            } else if (targBase > 10) {
                int decimalValue = anyBaseToDecimal(userNum, ogBase);
                String result = decimalToElevenPlus(decimalValue, targBase);
                System.out.println("[" + userNum + "] (base [" + ogBase + "]) = [" + result + "] (base [" + targBase + "])");
            } else {
                int decimalValue = anyBaseToDecimal(userNum, ogBase);
                int result = decimalToAnyBase(decimalValue, targBase);
                System.out.println("[" + userNum + "] (base [" + ogBase + "]) = [" + result + "] (base [" + targBase + "])");
            }

            // Ask the user if they want to continue
            System.out.println("Would you like to perform another conversion? (yes/no)");
            continueConversion = sc.next();
        }

        System.out.println("Goodbye!");
        sc.close(); 
    }

    // Validate that every digit/letter is in og base
    private static boolean isValidInBase(String s, int base) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int d = Character.digit(c, base); 
            if (d < 0) return false;
        }
        return true;
    }

    // Convert a base > 10 number (in string) to decimal
    public static int elevenPlusToDecimal(String hex, int ogBase) {
        hex = hex.toUpperCase();
        int value = 0;
        for (int i = 0; i < hex.length(); i++) {
            char c = hex.charAt(i);
            int digit;
            switch (c) {
                case 'A': 
                    digit = 10; 
                    break;
                case 'B': 
                    digit = 11; 
                    break;
                case 'C': 
                    digit = 12; 
                    break;
                case 'D': 
                    digit = 13; 
                    break;
                case 'E': 
                    digit = 14; 
                    break;
                case 'F': 
                    digit = 15; 
                    break;
                default:  
                digit = c - '0'; 
                break;
            }
            value = value * ogBase + digit;
        }
        return value;
    }

    // Convert decimal to base 11-16
    public static String decimalToElevenPlus(int decimal, int targBase) {
        if (decimal == 0) return "0";
        String result = "";
        while (decimal > 0) {
            int remainder = decimal % targBase;
            String digit;
            switch (remainder) {
                case 10: 
                    digit = "A"; 
                    break;
                case 11: 
                    digit = "B"; 
                    break;
                case 12: 
                    digit = "C"; 
                    break;
                case 13: 
                    digit = "D"; 
                    break;
                case 14: 
                    digit = "E"; 
                    break;
                case 15: 
                    digit = "F"; 
                    break;
                default: 
                digit = Integer.toString(remainder); 
                break;
            }
            result = digit + result;
            decimal /= targBase;
        }
        return result;
    }

    // Convert any base <= 10 to decimal
    public static int anyBaseToDecimal(String num, int base) {
        int value = 0;
        for (int i = 0; i < num.length(); i++) {
            int digit = Character.getNumericValue(num.charAt(i));
            value = value * base + digit;
        }
        return value;
    }

    // Convert decimal to any base <= 10
    public static int decimalToAnyBase(int decimal, int base) {
        if (decimal == 0) return 0;
        int result = 0;
        int place = 1;
        while (decimal > 0) {
            int remainder = decimal % base;
            result = remainder * place + result;
            decimal /= base;
            place *= 10;
        }
        return result;
    }
}
