import java.io.*;

public class Translator {
    public static void main(String[] args) throws Exception {
        Parser p = new Parser(new Scanner(new InputStreamReader(System.in)));
        p.parse();
    }
}
