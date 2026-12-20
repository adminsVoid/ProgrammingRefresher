package NumberConverter;

import NumberConverter.NumberConverterExceptions.*;

public class Main {
    NumberConverterMenu ncm = new NumberConverterMenu();
    NumberConverterProcessor ncp = new NumberConverterProcessor();
    void main() {
        while (true) {
            IO.println("1) Decimal -> Binary,Octal,Hex\n2) Base -> Decimal\n3) Characters\n4) Bitwise operations\n0) Exit");
            String choice = IO.readln("Choice : ").trim();
            if (choice.equals("0")) break;
            try {
                switch (choice) {
                    case "1" -> ncm.menuDecimalConversions();
                    case "2" -> ncm.menuFromBaseToDecimal();
                    case "3" -> ncm.menuCharValues();
                    case "4" -> ncp.bitwiseOperationCalculator();
                    default -> throw new DispatchException("Unkown menu option: " + choice);
                }
            } catch (InputException | ConversionException | DispatchException | IndexOutOfBoundsException e) {
                IO.println("Error: " + e.getMessage());
            }
        }
    }
}
