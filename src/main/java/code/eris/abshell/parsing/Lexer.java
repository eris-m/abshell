package code.eris.abshell.parsing;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Lexer {
    public Lexer(char[] chars) {
        this.chars = chars;
    }

    public Lexer(String str) {
        this(str.toCharArray());
    }

    public Lexer(List<Character> chars) {
        this(chars.toString());
    }

    public Optional<Token> lexNext() {
         if (isFinished()) {
             return Optional.empty();
         }

         return lexSingle(c -> c == '$', _ -> new Token.Dollar())
                 .or(() -> lexSingle(c -> c == '=', _ -> new Token.Equals()))
                 .or(() -> lexWhile(Character::isAlphabetic, Token.Alpha::new))
                 .or(() -> lexWhile(Character::isDigit, s -> new Token.Digit(Integer.parseInt(s))))
                 .or(() -> lexSingle(_ -> true, Token.Unknown::new));
    }

    public boolean isFinished() {
        return startIndex >= chars.length;
    }

    private Optional<Token> lexSingle(Predicate<Character> predicate, Function<Character, Token> token) {
        if (isFinished()) {
            return Optional.empty();
        }

        char ch = chars[startIndex];
        if (!predicate.test(ch)) {
            return Optional.empty();
        }

        startIndex++;
        return Optional.of(token.apply(ch));
    }

    private Optional<Token> lexWhile(Predicate<Character> predicate, Function<String, Token> token) {
        int i;
        for (i = startIndex; i < chars.length; i++) {
            if (!predicate.test(chars[i])) {
                break;
            }
        }

        if (i == startIndex) {
            return Optional.empty();
        }

        String str = new String(chars, startIndex, i - startIndex);
        Token tk = token.apply(str);

        startIndex = i;
        return Optional.of(tk);
    }

    int startIndex = 0;
    char[] chars;
}
