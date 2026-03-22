package part2;

import java_cup.runtime.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Please type your arithmethic expression:");
        Parser p = new Parser(new Scanner(new InputStreamReader(System.in)));
        p.parse();
    }
}
