JFLEX = java -jar ../jflex-full-1.9.1.jar
CUP = java -jar ../java-cup-11b.jar
CUPR = ../java-cup-11b-runtime.jar:.


all: compile

Scanner.java: scanner.flex
	$(JFLEX) scanner.flex

Parser.java sym.java: parser.cup
	$(CUP) -interface -parser Parser parser.cup

compile: Scanner.java Parser.java sym.java
	javac -cp $(CUPR) Main.java Scanner.java Parser.java sym.java

execute: compile
	@java -cp $(CUPR) Main > Output.java

test: execute
	javac Output.java
	@echo "\nOutput is:"
	@java Output

clean:
	rm -f *.class *~ Parser.java Scanner.java sym.java Output.java
