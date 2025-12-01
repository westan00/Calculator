# Compilation
To compile use:
```shell
make all
``` 

To run use:
```shell 
make run
``` 

To clean, compile and run use:
```shell  
make runFull
``` 

To run all system tests use:
```shell  
make test
``` 

To run ast tests use:
```shell  
Run through java test extension
``` 

To run system test 1 use:
```shell  
make test_sys_one
``` 

To run system test 2 use:
```shell  
make test_sys_two
``` 

To run system test 3 use:
```shell  
make test_sys_three
``` 

# Usage
This program is a simple symbolic calculator that can handle variable assignment, addition, multiplication, divison, subtraction, Logaritms, Sinus, Cosine, Exponentials, scopes for nested assignments, conditionals, function definition and calling.
To use the calculator type your expression and it will be evaluated. Note that for variable assignment the left hand side is what is to be assigned and the right hand side
should only contaian one variable. There is also 4 constants that are in the program from start, pi, e, L and Answer if you write these into the terminal they will evaluate
to thier respective values. There are also 3 commands that can be input into the console. Vars which prints all the stored Variables
, Quit which ends the program, and clear which clears all the stored variables. To run our makeshift tests type make runtest instead of make run. 
The predefined constants assigned variables cannot be used as parameters. ex. function gcd(a, e) will not work as e is predefined. Functions do not support nested functions. 

# Error handling
If the input statment is in someway malformed we will throw an error with a specific error message telling the user what was wrong with the statement and then the
program will ask the user for a new expression. 
