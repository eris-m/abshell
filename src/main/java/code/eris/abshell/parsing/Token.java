package code.eris.abshell.parsing;

public sealed interface Token {
    record Alpha(String contents) implements Token {
        @Override
        public String toString() {
            return contents;
        }
    }
    record Digit(int digits) implements Token {
        @Override
        public String toString() {
            return Integer.toString(digits);
        }
    }

    record Unknown(char ch) implements Token {
        @Override
        public String toString() {
            return Character.toString(ch);
        }
    }

    record Dollar() implements Token {
        @Override
        public String toString() {
            return "$";
        }
    }

    record Equals() implements Token {
        @Override
        public String toString() {
            return "=";
        }
    }

}
