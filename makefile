PHONY: test

all:
	javac -d classes -sourcepath src src/org/ioopm/calculator/Calculator.java

testOld:
	javac -d classes/test -sourcepath src src/org/ioopm/calculator/Test.java

runtestOld:
	java -cp classes/test org.ioopm.calculator.Test

run:
	java -cp classes org.ioopm.calculator.Calculator

runFull:
	make clean
	make all
	make run

clean:
	rm -rf classes
	rm -rf classes/test

test_sys_one:
	java -cp classes org.ioopm.calculator.Calculator < src/test/Sys_tests/inputone.txt > src/test/Sys_tests/outputone.txt
	diff -w src/test/Sys_tests/outputone.txt src/test/Sys_tests/expectedone.txt

test_sys_two:
	java -cp classes org.ioopm.calculator.Calculator < src/test/Sys_tests/inputtwo.txt > src/test/Sys_tests/outputtwo.txt
	diff -w src/test/Sys_tests/outputtwo.txt src/test/Sys_tests/expectedtwo.txt

test_sys_three:
	java -cp classes org.ioopm.calculator.Calculator < src/test/Sys_tests/inputthree.txt > src/test/Sys_tests/outputthree.txt
	diff -w src/test/Sys_tests/outputthree.txt src/test/Sys_tests/expectedthree.txt

test:
	make all
	make test_sys_one
	make test_sys_two
	make test_sys_three
