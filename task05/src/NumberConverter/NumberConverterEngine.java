package NumberConverter;

import NumberConverter.NumberConverterExceptions.*;

public class NumberConverterEngine {
    private final NumberConverterProcessor ncp = new NumberConverterProcessor();

    String convert(int n, int base) {
        return switch (base) {
            case 2 -> ncp.toBinary(n);
            case 8 -> ncp.toOctal(n);
            case 16 -> ncp.toHex(n);
            default -> throw new DispatchException("Unsupported base" + base);
        };
    }

    String convert(int n) {
        return convert(n, 2);
    }

    String convert(char c, int base) {
        return convert((int) c, base);
    }

    String convert(String number, int fromBase, int toBase) {
        int decimal = ncp.toDecimal(number, fromBase);
        return convert(decimal, toBase);
    }
}
