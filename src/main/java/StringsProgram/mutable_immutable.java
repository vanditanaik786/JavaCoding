
package StringsProgram;

public class mutable_immutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s= new String ("Welcome");
		s.concat("to Java");
		System.out.println(s); // String is Immutable: cannot change the original value
		
		
// StringBuffer is Mutable: can change the original vale		
		StringBuffer sb= new StringBuffer ("Welcome");
		sb.append(" to Java");
		System.out.println(sb); 
		
		StringBuilder sbl= new StringBuilder ("Welcome");
		sbl.append(" vandita");
		System.out.println(sbl); 
		
	}

}
