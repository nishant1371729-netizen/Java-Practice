package practice;

public class MODULE4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		String is not a primitive data type, it is also called as class.
		
		System.out.println("Nishant");
		
//	     It help to find the length of the string.
		
		String a = "apple";
     	int x = a.length(); 
		System.out.println(x);
		
//	    it help to print the character present in string .

		String b = "Nishant";
		char ch = b.charAt(1); 
	
		System.out.println(ch);
		
		
//		Note - Also remember in coding the count start from 0.
	
//		// it gives the part of the string .
		String f =b.substring(0,4);
		System.out.println(f);
		
//		 find the position of the words present in string.
		
		String d = " hellow everyone , I am Nishant Nishant";
		int ind = d.indexOf("Nishant",25); // 25 tell the find the words after the 25 character..
		System.out.println(ind);
		int index = d.lastIndexOf("everyone");// if we add lastindexOf then the method see from right to left ...
		System.out.println(ind);
		
//		Compare the string using the method..
		String e = "HELLOW";
		if(e.equals("HELLOW")) {
			System.out.println("same");
		}
//		2nd method to compare the String..
		
		String h ="NISHANT";
		String g ="NISHANT";
		if(h.equals(g)) {
			System.out.print("same same but diffrent");
		}
		
		
		
		
		
	}

}

