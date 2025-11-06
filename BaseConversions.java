import java.util.Scanner;

public class BaseConversions{
    
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter 1 to convert binary → decimal.");
        System.out.println("Enter 2 to convert decimal → binary.");
        System.out.println("Enter 3 to convert number (base 2–9) → decimal.");
        System.out.println("Enter 4 to convert decimal → base (2–9).");
        System.out.println("Enter 5 to convert hexadecimal → decimal.");
        System.out.println("Enter 6 to convert decimal → hexadecimal.");
        int choice = sc.nextInt();
        
        System.out.println("Enter the number to convert");
        String num = sc.next();
        
        if (choice == 1){
            System.out.println(binaryToDecimal(num));
        }
        else if (choice == 2){
            System.out.println(decimalToBinary(num));
        }
        else if (choice == 3){
            System.out.println(toDecimal(num, getBase(sc)));
        }
        else if (choice == 4){
            System.out.println(fromDecimal(Integer.parseInt(num), getBase(sc)));
        }
        else if (choice == 5){
            System.out.println(toDecimalHex(num));
        }
        else if (choice == 6){
            System.out.println(fromDecimalHex(Integer.parseInt(num)));
        }
        else{
            System.out.println("Not an Option, Try Again.");
        }
        
        sc.close();
    }

    public static int getBase(Scanner sc){
        System.out.println("Enter base (2–9)");
        return sc.nextInt();
    }
    
    public static int binaryToDecimal(String binary){
        int result = 0;
        int base = 2;

        for (int i = 0; i < binary.length(); i++){
            String d = binary.substring(i, i + 1);
            result += Integer.parseInt(d) * Math.pow(base, binary.length() - 1 - i);
        }
        return result;
    }
    
    public static String decimalToBinary(String decimal){
        int dec = Integer.parseInt(decimal);
        String fin = "";
        while (dec > 0){
            fin = (dec % 2) + fin;
            dec = dec / 2;
        }
        if(fin.equals("")) return "0";
        return fin;
    }

    public static int toDecimal(String num, int base){
        int value = 0;
        for(int i = 0; i < num.length(); i++){
            int digit = Character.getNumericValue(num.charAt(i));
            value = value * base + digit;
        }
        return value;
    }

    public static String fromDecimal(int decimal, int base){
        if(decimal == 0) return "0";
        String result = "";
        while(decimal > 0){
            int rem = decimal % base;
            result = rem + result;
            decimal /= base;
        }
        return result;
    }

    public static int toDecimalHex(String hex){
        hex = hex.toUpperCase();
        int value = 0;
        for(int i = 0; i < hex.length(); i++){
            char c = hex.charAt(i);
            int digit;
            switch(c){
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
            value = value * 16 + digit;
        }
        return value;
    }

    public static String fromDecimalHex(int decimal){
        if(decimal == 0) return "0";
        String result = "";
        while(decimal > 0){
            int rem = decimal % 16;
            String digit;
            switch(rem){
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
                digit = Integer.toString(rem); 
                break;
            }
            result = digit + result;
            decimal /= 16;
        }
        return result;
    }
}
