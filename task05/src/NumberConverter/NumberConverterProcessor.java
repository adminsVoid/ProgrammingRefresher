package NumberConverter;

import NumberConverter.NumberConverterExceptions.*;

public class NumberConverterProcessor {
    char digitToChar(int value) {
        if (value >= 0 && value <= 9) {
            return (char) ('0' + value);
        } else if (value >= 10 && value <= 15) {
            return (char) ('A' + (value - 10));
        }
        throw new ConversionException("Invalid digit value: " + value);
    }

    String toBinary(int n) {
        String result = "";
        do {
            int digit = n & 1;
            result = digitToChar(digit) + result;
            n >>>= 1;
        } while (n != 0);
        return result;
    }

    String toOctal(int n) {
        String result = "";
        do {
            int digit = n & 7;
            result = digitToChar(digit) + result;
            n >>>= 3;
        } while (n != 0);
        return result;
    }

    String toHex(int n) {
        String result = "";
        do {
            int digit = n & 0xF;
            result = digitToChar(digit) + result;
            n >>>= 4;
        } while (n != 0);
        return result;
    }

    String toBinary(int n, int positions) {
        if (positions < 0) {
            throw new ConversionException("Digit count must not be negative: " + positions);
        }
        String bin = toBinary(n);
        while (bin.length() < positions) {
            bin = "0" + bin;
        }
        return bin;
    }

    int digitValue(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        } else if (c >= 'A' && c <= 'F') {
            return c - 'A' + 10;
        } else if (c >= 'a' && c <= 'f') {
            return c - 'a' + 10;
        } else {
            return -1;
        }
    }

    int toDecimal(String number, int base) {
        if (number == null || number.isEmpty()) {
            throw new InputException("Number must not be empty or null");
        }
        String s = number.toLowerCase();
        int start = s.startsWith("0b") || s.startsWith("0x") ? 2 : (s.startsWith("0") && s.length() > 1 ? 1 : 0);
        int b = s.startsWith("0b") ? 2 : (s.startsWith("0x") ? 16 : (start == 1 ? 8 : base));
        if (start >= s.length() || (b != 2 && b != 8 && b != 10 && b != 16)) {
            throw new InputException("Invalid format or base");
        }
        int result = 0;
        for (int i = start; i < s.length(); i++) {
            int v = digitValue(s.charAt(i));
            if (v < 0 || v >= b) {
                throw new ConversionException("Invalid digit for base " + b);
            }
            result = result * b + v;
        }
        return result;
    }

    char toggleCase(char c) {
        if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
            return (char) (c ^ 32);
        }
        return c;
    }

    void bitwiseOperationCalculator() {
        String preA = IO.readln("a: ").trim();
        String preB = IO.readln("b: ").trim();
        if (preA.startsWith("--") || preB.startsWith("--")) {
            throw new InputException("Invalid sign");
        }
        int a = toDecimal(preA.replace("-", ""), 10);
        a = preA.startsWith("-") ? -a : a;
        int b = toDecimal(preB.replace("-", ""), 10);
        b = preB.startsWith("-") ? -b : b;
        String[] labels = {"a", "b", "a & b", "a | b", "a ^ b", "~a", "a << 2", "a >> 2"};
        int[] values = {a, b, a & b, a | b, a ^ b, ~a, a << 2, a >> 2};
        for (int i = 0; i < values.length; i++) {
            String bin = toBinary(values[i]);
            while (bin.length() < 8) {
                bin = "0" + bin;
            }
            System.out.printf("%-6s %11d %s%n", labels[i], values[i], bin);
        }
    }
}
