void main() {

    String s1 = "Tuna-Pizza";
    String s2 = new String("Thunfisch-Pizza");
    String s3 = "Hawaii-Pizza";
    String s4 = "Salami Pizza";

    // prefix, suffix, infix and repetitions
    boolean s1HasPrefix = s1.startsWith("Tuna");
    boolean s2HasSuffix = s2.endsWith("Pizza");
    boolean s3HasInfix = s3.contains("-");
    IO.println("Prefix of s1: " + s1HasPrefix +" Infix of s3 : " + s3HasInfix + "Suffix: " + s2HasSuffix);


}