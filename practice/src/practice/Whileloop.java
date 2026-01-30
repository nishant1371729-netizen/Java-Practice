package practice;

public class Whileloop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		 While loop help to write same things again and again ..
//		boolean a =true;
		
		int a = 0;
		while(a<50) {
			System.out.println("sorry");
			a = a+1;
			
			if(a==10) {   // it is used to break the loop and go to next line 
				break;
			}
			
			
		}
		System.out.println("Nishant");

//		for loop ...
		
		for(int i=0 ; i<100; i++) {
			System.out.println(i+ "  sorry");
			if(i==20) {          // Also used break condition also..........
				break;
			}
			
		}
	
//		How to print the string in while and for loop........
		String d = " nishant";
		int x = d.length();
		
		for( int i=0;i<x;i++) {   ////  if we went to write the character from right to left then condition is for(i=n-1;i>=0;i--)
			char ch = d.charAt(i);
			System.out.println("position of the character " +i+ " character is  "+ch);
		}
		
//		print the no. divisible by 3 from 3 to 50......
		
		for (int y=3;y<=50;y=y+3) {
			System.out.println(y);
			
		}
		
//		 Nested loop......
		int count =0;
		for(int i=0;i<5;i++) {
			for(int z=0;z<10;z++) {
				System.out.println("i "+i+ " z "+z);
			    count++;
				System.out.println(count);
			}
		}
		
		

		}
	
		
	
		
		
		
		

	}


