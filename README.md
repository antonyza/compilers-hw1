# String Parser and Translator
Implementation of a LL(1) parser for a string evaluator and a translator to Java for a simple language.

## Academic Info:
Αντώνιος Ζαχαράκης (Α.Μ: 1115202300047)

## How to run:
### Part 1:
To compile and execute the string evaluator:
```bash
cd src/part1
make execute
```

### Part 2:
To compile and execute the parser either with input from the keyboard or from a custom file:
```bash
cd src/part2

# To run with manual input:
make execute

# To run with a file:
make execute < inputFile
```
The above will create a Main.java file if successful which will be the translated Java code that can be run with:
```bash
javac Main.java
java Main
```

To compile, execute and test the output Main.java file in one go:
```bash
# To run with manual input:
make test

# To run with a file:
make test < inputFile
```
