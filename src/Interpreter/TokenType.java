package Interpreter;

enum TokenType {

    // Single character tokens
    LEFT_PAREN, RIGHT_PAREN, LEFT_SQUARE, RIGHT_SQUARE, LEFT_CURLY, RIGHT_CURLY,        // ( ) [ ] { }
    SEMICOLON, COMMA, QUESTION, COLON,                                                  // ; , ? :

    // Arithmetic tokens
    PLUS, MINUS, STAR, SLASH, CARET, PERCENT,                                           // + - * / ^ %
    PLUS_PLUS, MINUS_MINUS,                                                             // ++ --

    // Assignment tokens
    ASSIGN, PLUS_EQUALS, MINUS_EQUALS, STAR_EQUALS, SLASH_EQUALS, PERCENT_EQUALS,       // = += -= *= /= %=

    // Comparison tokens
    GREATER, GREATER_EQUAL, LESS, LESS_EQUAL, EQUAL_EQUAL, NOT_EQUAL,                   // > >= < <= == !=

    // Logical tokens
    NOT, AND, OR,                                                                       // ! && ||

    // Literals
    IDENTIFIER, INT_NUMBER, FLOAT_NUMBER,                                               // x, 123, 12.34,
    CHAR_LITERAL, STRING_LITERAL, INCLUDE,                                              // 'a', "hello"

    // Booleans
    TRUE, FALSE,

    // Keywords
    INT, FLOAT, BOOL, CHAR, STRING, VOID,

    // Control Flow
    IF, ELSE, RETURN, SWITCH, CASE, DEFAULT,
    PRINT, FUN, NULL,

    // Looping
    WHILE, FOR, DO, BREAK, CONTINUE,

    EOF
}
