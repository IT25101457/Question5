class Calculator
{
 public static int add(int a, int b){
  return a+b;
 }
 public static int multiply(int a, int b ){
  return a*b;
 }
 public static int square(int x){
  return x*x;
 }
}

public class Main
{
 public static void main(String[]args)
 {
    Calculator calc = new Calculator();
	
	int result1 = calc.square(
	    calc.add(calc.multiply(3,4),
		calc.multiply(5,7))
		);
		
	int result2 = calc.add(
	    calc.square(calc.add(4,7)),
		calc.square(calc.add(8,3))
		);

	System.out.println("Result of Expression 1: "+ result1);
	
	System.out.println("Result of Expression 2: "+ result2);
	
 }
}