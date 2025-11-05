package Interpreter;

public class Token {
    private final TokenType tokenType;
    private final String lexeme;
    private final int line_number;
    private final int start_column;
    private final int end_column;
    private Object literal;

    Token(TokenType tokenType, String lexeme, int line_number, int start_column, int end_column) {
        this.tokenType = tokenType;
        this.lexeme = lexeme;
        this.line_number = line_number;
        this.start_column = start_column;
        this.end_column = end_column;
    }

    Token(TokenType tokenType, String lexeme, int line_number, int start_column, int end_column, Object literal) {
        this(tokenType, lexeme, line_number, start_column, start_column);
        this.literal = literal;
    }

    public TokenType getTokenType() {
        return tokenType;
    }

    public String getLexeme() {
        return lexeme;
    }

    public int getLine_number() {
        return line_number;
    }

    public int getStart() {
        return start_column;
    }

    public int getEnd() {
        return end_column;
    }

    public Object getLiteral() {
        return literal;
    }

    public String toString() {
        String literalStr = (literal != null) ? " (" + literal + ")" : "";
        return tokenType + " " + lexeme + literalStr + " at Line " + line_number;
    }
}
