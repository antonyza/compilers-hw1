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

    public int evaluate() throws IOException, ParseError {
        return 0;
    }
}
