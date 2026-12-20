package NumberConverter;

public class NumberConverterExceptions {
     static class InputException extends RuntimeException{
        public InputException(String msg) {
            super(msg);
        }
    }

    static class ConversionException extends RuntimeException {
        public ConversionException(String msg) {
            super(msg);
        }
    }

    static class DispatchException extends RuntimeException {
        public DispatchException(String msg) {
            super(msg);
        }
    }
}