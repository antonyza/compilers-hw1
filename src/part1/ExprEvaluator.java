import java.io.IOException;
import java.io.InputStream;

public class ExprEvaluator {
    private final InputStream in;
    private int lookahead;

    public ExprEvaluator(InputStream in) throws IOException {
        this.in = in;
        lookahead = in.read();
    }

    // entry point (exp -> term expTail)
    // generally following the lookahead table in the LL1_grammar file for each non-terminal
    // consuming only at rules which have terminals
    public String evaluate() throws IOException, ParseError {
        String value = exp();

        if (!isEOF(lookahead)) {
            throw new ParseError();
        }

        return value;
    }

    // exp -> term expTail
    private String exp() throws IOException, ParseError {
        if (lookahead == '(' || isLetter(lookahead)) {
            String term = term();
            String expTail = expTail();

            // expTail has / so remove expTail suffix if it is a suffix (handles / right-assosiativity since expTail may call exp again)
            if (term.endsWith(expTail)){
                return term.substring(0, term.length() - expTail.length());
            }else{
                return term;
            }
        }else{
            throw new ParseError();
        }
    }

    // term -> factor termTail
    private String term() throws IOException, ParseError {
        if (isLetter(lookahead) || lookahead == '(') {
            String factor = factor();
            String termTail = termTail();

            return factor + termTail; // termTail has the processed ** factors
        }else{
            throw new ParseError();
        }
    }

    // expTail -> / exp | e
    private String expTail() throws IOException, ParseError {
        if (lookahead == '/') { // expTail -> / exp
            consume(lookahead); // / terminal

            String exp = exp();

            return exp;
        }else if (lookahead == ')' || isEOF(lookahead)) { // expTail -> e
            return "";
        }else{
            throw new ParseError();
        }
    }

    // factor -> (exp) | str
    private String factor() throws IOException, ParseError {
        if (isLetter(lookahead)) { // factor -> str
            String str = str();

            return str;
        }else if (lookahead == '(') { // factor -> (exp)
            consume(lookahead); // ( terminal

            String exp = exp();

            consume(')'); // ) terminal

            return exp;
        }else{
            throw new ParseError();
        }
    }

    // termTail -> ** factor termTail | e
    private String termTail() throws IOException, ParseError {
        if (isEOF(lookahead) || lookahead == ')' || lookahead == '/'){ // termTail -> e
            return "";
        }else if (lookahead == '*') { // termTail -> ** factor termTail
            consume(lookahead); // * terminal
            consume('*');

            String rightFactor = factor();
            String termTail = termTail();

            return rightFactor + rightFactor + termTail; // like a queue of double concatenations returning to term() caller
        }else{
            throw new ParseError();
        }
    }

    // str -> char strTal
    private String str() throws IOException, ParseError{
        if (isLetter(lookahead)) {
            String charr = charr();
            String strTail = strTail();

            return charr + strTail; // concatenate
        }else{
            throw new ParseError();
        }
    }

    // char -> a-z | A-Z
    private String charr() throws IOException, ParseError{
        if (isLetter(lookahead)) {
            int charr = lookahead;
            consume(lookahead); // letters are terminals

            return Character.toString((char) charr); // return the char read
        }else{
            throw new ParseError();
        }
    }

    // strTail -> str | e
    private String strTail() throws IOException, ParseError{
        if (isLetter(lookahead)) { // strTail -> str
            String str =  str();

            return str;
        }else if (isEOF(lookahead) || lookahead == ')' || lookahead == '/' || lookahead == '*'){ // strTail -> e
            return "";
        }else{
            throw new ParseError();
        }
    }

    private void consume(int symbol) throws IOException, ParseError {
        if (lookahead == symbol)
            lookahead = in.read();
        else
            throw new ParseError();
    }

    private boolean isLetter(int c) {
        return (c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z');
    }

    private boolean isEOF(int c){
        return c == -1 || c == '\n' || c == '\r';
    }
}
