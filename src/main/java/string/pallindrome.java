package string;

public class pallindrome {
	 public static void main(String args[]) {
		 int x = 121;
		 String a = Integer.toString(x);
		 String b = "";
		 for(int i =a.length()-1 ; i>= 0; i--) {
			 b=b+a.charAt(i);
		 }
	        
	        System.out.println(b);
	        if(a.equals(b)) {
	        	System.out.println("true");
	        } else System.out.println("false");
	 }
}
