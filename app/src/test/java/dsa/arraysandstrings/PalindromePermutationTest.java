package dsa.arraysandstrings;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class PalindromePermutationTest {
    private void assertAllSolutions(
        boolean expected,
        String input
    ) {
        assertEquals(
            expected,
            PalindromePermutation.palindromePermutation(input),
            "HashMap solution failed"
        );

        assertEquals(
            expected,
            PalindromePermutation.isPermutationOfPalindrome(input),
            "frequency-table solution failed"
        );

        assertEquals(
            expected,
            PalindromePermutation.palindromePermutationOpt(input),
            "optimized frequency-table solution failed"
        );

        assertEquals(
            expected,
            PalindromePermutation.palindromePermutationBitVector(input),
            "bit-vector solution failed"
        );
    }

    @SuppressWarnings("unused")
    private static Stream<Arguments> palindromePermutationTestCases() {
        return Stream.of(
            Arguments.of(true, "Tact Coa"),
            Arguments.of(true, "racecar"),
            Arguments.of(true, "aabbcc"),
            Arguments.of(true, "aabbc"),
            Arguments.of(true, "Aa Bb"),
            Arguments.of(false, "abc"),
            Arguments.of(false, "aabbcd"),
            Arguments.of(true, ""),
            Arguments.of(true, "   ")
        );
    }

    @ParameterizedTest(
        name = "[{index}] \"{1}\" returns {0}"
    )
    @MethodSource("palindromePermutationTestCases")
    void determinesWhetherPhraseIsPalindromePermutation(
        boolean expected,
        String input
    ) {
        assertAllSolutions(expected, input);
    }
}