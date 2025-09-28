package code.eris.abshell.test;

import code.eris.abshell.parsing.Lexer;
import code.eris.abshell.parsing.Token;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Optional;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class LexingTests {
    static Stream<Arguments> simpleArgs() {
        return Stream.of(
                Arguments.of(
                        "AEFijejoafoeaeoifOIJEFAOoieafiojaefooFOIJefajafei",
                        new Token.Alpha("AEFijejoafoeaeoifOIJEFAOoieafiojaefooFOIJefajafei")
                ),
                Arguments.of(
                        "1234",
                        new Token.Digit(1234)
                ),
                Arguments.of(
                        "$",
                        new Token.Dollar()
                ),
                Arguments.of(
                        "=",
                        new Token.Equals()
                )
        );
    }

    @ParameterizedTest
    @MethodSource("simpleArgs")
    void testSimple(String input, Token expected) {
        Lexer lexer = new Lexer(input);

        Optional<Token> tk = lexer.lexNext();
        assertFalse(tk.isEmpty());

        assertEquals(expected, tk.get());
    }
}
