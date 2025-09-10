package LeetCode;

public class Pgrm1 {

//Write a Java Program to generate Output "aabbbcccc" with the input "a2b3c4"
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 String input = "a4b3c4";
		  String output="";

	        for (int i = 0; i < input.length(); i += 2) {
	            char letter = input.charAt(i);           // get letter
	            char num = input.charAt(i + 1);  
	            int count=Character.getNumericValue(num);// directly convert digit char to int
	            for(int j=0;j<count;j++)
	            {
	            	output=output+letter;
	            }
	            
	        }
	        System.out.println(output);
	}

}
