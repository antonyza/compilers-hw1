package part2;

import java_cup.runtime.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Parser p = new Parser(new Scanner(new InputStreamReader(System.in)));
        p.parse();
    }
}
