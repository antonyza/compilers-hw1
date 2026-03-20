package part1;

import java.io.IOException;
import java.io.InputStream;

public class ExprEvaluator {
    private final InputStream in;
    private int lookahead;

    public ExprEvaluator(InputStream in) throws IOException {
        this.in = in;
        lookahead = in.read();
    }

    public String evaluate() throws IOException, ParseError {
        String value = exp();

        if (lookahead != -1 && lookahead != '\n')
            throw new ParseError();

        return value;
    }

    private String exp() throws IOException, ParseError {
        if (lookahead == '(' || isLetter(lookahead)) {
            consume(lookahead);

            String term = term();
            String expTail = expTail();

            // remove expTail suffix if it is a suffix
            if (term.endsWith(expTail)){
                return term.substring(0, term.length() - expTail.length());
            }else{
                return term;
            }
        }else{
            throw new ParseError();
        }
    }

    private String term() throws IOException, ParseError {
        if (isLetter(lookahead) || lookahead == '(') {
            consume(lookahead);

            String factor = factor();
            String termTail = termTail();

            return factor + termTail + termTail; // concatenate twice
        }else{
            throw new ParseError();
        }
    }

    private String expTail() throws IOException, ParseError {
        if (lookahead == '/') {
            consume(lookahead);

            String exp = exp();

            return exp;
        }else if (lookahead == ')') {
            consume(lookahead);
            return "";
        }else if (lookahead == -1){
            return "";
        }else{
            throw new ParseError();
        }
    }

    private String factor() throws IOException, ParseError {
        if (isLetter(lookahead)) {
            consume(lookahead);

            String str = str();

            return str;
        }else if (lookahead == '(') {
            consume(lookahead);

            String exp = exp();

            consume(')');

            return exp;
        }else{
            throw new ParseError();
        }
    }

    private String termTail() throws IOException, ParseError {
        if (lookahead == -1 || lookahead == ')' || lookahead == '/'){
            return "";
        }else if (lookahead == '*') {
            consume(lookahead);
            consume('*');

            String factor = factor();
            String termTail = termTail();

            return factor;
        }else{
            throw new ParseError();
        }
    }

    private String str() throws IOException, ParseError{
        if (isLetter(lookahead)) {
            consume(lookahead);

            String charr = charr();
            String strTail = strTail();

            return charr + strTail; // concatenate
        }else{
            throw new ParseError();
        }
    }

    private String charr() throws IOException, ParseError{
        if (isLetter(lookahead)) {
            int charr = lookahead;
            consume(lookahead);

            return String.valueOf(charr); // return the char read
        }else{
            throw new ParseError();
        }
    }

    private String strTail() throws IOException, ParseError{
        if (isLetter(lookahead)) {
            String str =  str();

            return str;
        }else if (lookahead == -1 || lookahead == ')' || lookahead == '/' || lookahead == '*'){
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
}
