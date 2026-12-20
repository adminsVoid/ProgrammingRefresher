package NumberConverter;

public class NumberConverterMenu {
    NumberConverterProcessor ncp = new NumberConverterProcessor();
    NumberConverterEngine nce = new NumberConverterEngine();
    void menuDecimalConversions() {
        String raw = IO.readln("Decimal number: ").trim();
        int n;
        if (raw.startsWith("-")) {
            n = -ncp.toDecimal(raw.substring(1), 10);
        } else {
            n = ncp.toDecimal(raw, 10);
        }
        IO.println("Binary: " + nce.convert(n));
        IO.println("Octal: " + nce.convert(n, 8));
        IO.println("Hex: " + nce.convert(n, 16));
    }

    void menuFromBaseToDecimal() {
        int base = ncp.toDecimal(IO.readln("Source base (2, 8, 10, 16): ").trim(), 10);
        String raw = IO.readln("Number: ").trim();
        int dec;
        if (raw.startsWith("-")) {
            dec = -ncp.toDecimal(raw.substring(1), base);
        } else {
            dec = ncp.toDecimal(raw, base);
        }
        IO.println("Decimal: " + dec);
        if (!raw.startsWith("-")) {
            IO.println("Hex: " + nce.convert(raw, base, 16));
        }
    }

    void menuCharValues() {
        String word = IO.readln("Word: ");
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            String bin = ncp.toBinary(c, 8);
            System.out.printf("%c (-> %c) %4d %8s 0x%s%n", c, ncp.toggleCase(c), (int) c, bin, nce.convert(c, 16));
        }
    }
}
