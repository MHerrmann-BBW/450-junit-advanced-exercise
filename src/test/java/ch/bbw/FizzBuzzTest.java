package ch.bbw;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static java.lang.Thread.sleep;
import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzTest {
    FizzBuzz fizzBuzz;

    @BeforeEach
    void setUp() {
        fizzBuzz = new FizzBuzz();
    }

    @Test
    void fizzBuzz_3() {
        int i = 3;

        String result = fizzBuzz.fizzBuzz(i);

        assertEquals(FizzBuzz.FIZZ, result, "wrong fizzbuzz");
    }

    @Test
    @Tag("slow")
    void fizzBuzz_slow() throws InterruptedException {
        int i = 3;

        sleep(5 * 1000);

        String result = fizzBuzz.fizzBuzz(i);

        assertEquals(FizzBuzz.FIZZ, result, "wrong fizzbuzz for 3");
    }

}