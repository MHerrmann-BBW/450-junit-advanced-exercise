package ch.bbw;

public class FizzBuzz {
    public static final String FIZZ = "fizz";
    public static final String BUZZ = "buzz";

    public String fizzBuzz(int i) {
        if(i % 5 == 0 && i % 3 == 0) {
            return FIZZ + BUZZ;
        } else if (i % 3 == 0) {
            return FIZZ;
        }
        else if (i % 5 == 0) {
            return BUZZ;
        }
        else {
            return String.valueOf(i);
        }
    }

    public String fizzBuzzYourChoice(int i, String fizz, String buzz, String fizzbuzz) {
        if(i % 5 == 0 && i % 3 == 0) {
            return fizzbuzz;
        } else if (i % 3 == 0) {
            return fizz;
        }
        else if (i % 5 == 0) {
            return buzz;
        }
        else {
            return String.valueOf(i);
        }
    }
}