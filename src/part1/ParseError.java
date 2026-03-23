public class ParseError extends Exception {
    @Override
    public String getMessage() {
        return "parse error";
    }
}