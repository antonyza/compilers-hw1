compile-part1:
	javac src/part1/*.java

run-part1: compile-part1
	java -cp src part1.Main

clean:
	rm -f src/part1/*.class