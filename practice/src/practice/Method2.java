package practice;

public class Method2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		for the introduced new method in java package 
//		1. create a method new class in java package and then introduced and use ...
		
		MethodsNew.Name("Nishant");
		MethodsNew.Name(45); 
		
		System.out.println("hellow");
		
		MethodsNew.multiplication(10,5);
		
		int ans = multiply100(4);
		System.out.println(ans);
		
		

	}
//	3. 
	public static int multiply100(int num) {
		int result =num*100;
		return result;
	}
}
