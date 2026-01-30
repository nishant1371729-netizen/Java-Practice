package practice;

public class Module7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// how to create own method in java 
		
		System.out.println("Nishant");
		
//		print ln is method and nishant is argument ...
		
		Printsomething();// calling the method  , this is the method without  argument ..
		
		Name("Nishant");// calling the method , this is the method with argument ..
		Name (45); // Here we add both the data type if one data type is not work it pass the next method.....
	
	}
//	 1.how to create own method in java 
	public static void Printsomething() {
		System.out.println("print something");
	}
	
//	2. creating the method with argument .........
	
	public static void Name(String name) {   // clear the data type .. is important 
		System.out.println("My name is "+name);
	}
	
//	we add both data type in one method.........
	public static void Name(int age) {   // clear the data type .. is important 
		System.out.println("My age is "+age);
	}

	
	
	

}
