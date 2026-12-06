int randomNumber = (int) (Math.random() * 100) + 1;
int tries = 0;
int falseTries = 3;

String numberOutOfRange = "Number is out of range";
String onlyCorrectInteger = "Error: Type only a correct Integer!";
String triesFailed = "Error: You have reached the maximum amount of failed tries. %nThe program terminates after %d tries.";
String correct1stTry = "Correct! You guessed it in %d try!";
String correctManyTries = "Correct! You guessed it in %d tries!";
String high = "Too high!";
String low = "Too low!";
String oneTry = " You only have one try for false inputs.";
String twoTries = " You only have two tries for false inputs.";
String end = "TERMINATED";

void main() {
    while (true) {
        int guess = 0;
        try {
            guess = Integer.parseInt(IO.readln("Guess the number (1 - 100): "));
            if (guess < 1 || guess > 100) {
                throw new IllegalArgumentException(numberOutOfRange);
            }
        } catch (NumberFormatException a) {
            if (falseTries > 2) {
                IO.println(onlyCorrectInteger + twoTries);
                falseTries--;
                continue;
            }
            else if (falseTries > 1) {
                IO.println(onlyCorrectInteger + oneTry);
                falseTries--;
                continue;
            }
            else if (falseTries > 0) {
                tries++;
                IO.println(triesFailed.formatted(tries));
                falseTries--;
                break;
            }

        } catch (IllegalArgumentException b) {
            if (falseTries > 2) {
                IO.println(numberOutOfRange + twoTries);
                falseTries--;
                continue;
            }
            else if (falseTries > 1) {
                IO.println(numberOutOfRange + oneTry);
                falseTries--;
                continue;
            }
            else if (falseTries > 0) {
                tries++;
                IO.println(triesFailed.formatted(tries));
                falseTries--;
                break;
            }

        } finally {
            if (falseTries >= 1) {
                tries++;
            }
            else if (falseTries == 0) {
                System.err.println(end);
            }
        }

        if (guess == randomNumber) {
            if (tries == 1) {
                IO.println(correct1stTry.formatted(tries));
                break;
            } else if (tries > 1) {
                IO.println(correctManyTries.formatted(tries));
                break;
            }

        } else if (guess > randomNumber) {
            IO.println(high);

        } else if (guess < randomNumber) {
            IO.println(low);
        }
    }
}
