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
        return "";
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
