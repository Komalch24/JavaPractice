package string;

public class IndexOfString {
	public static void main(String args[]) {
		
		String a = "flow";
		String b ="flower";
		
		//System.out.println(a.indexOf(b));
		
		int j = a.length();
		
		while(a.indexOf(b)!=0) {
			b= b.substring(0, b.length()-1);
			System.out.println(b + "    answ");
		}
	}
}



// indexOf return 0 if length of String is 0 ;