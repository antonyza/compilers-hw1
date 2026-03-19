package part1;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try{
            System.out.println((new ExprEvaluator(System.in)).evaluate());
        } catch (IOException | ParseError e) {
            System.err.println(e.getMessage());
        }
    }
}