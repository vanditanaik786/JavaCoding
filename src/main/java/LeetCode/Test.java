package LeetCode;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  String input = "a2b3c4";
		  String output="";

	        for (int i = 0; i < input.length(); i += 2) {
	            char letter = input.charAt(i);           // get letter
	            char num = input.charAt(i + 1);  // directly convert digit char to int
	            int count=Character.getNumericValue(num);
	            for(int j=0;j<count;j++)
	            {
	            	output=output+letter;
	            }
	            
	        }
	        System.out.println(output);
	}

}
