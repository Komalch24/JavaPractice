package string;

import java.util.Arrays;
import java.util.HashSet;

public class repeatCharacterFrequencyString {
	int a = 0;
	public static void main(String args[]) {
		String str ="abcdefabcdef";
		String str1 = "abcdefabcd";
		String arr[] = {"ab", "abc", "abcd", "ab"}; 
		HashSet<Character> hs = new HashSet<Character>();
		HashSet<Character> hs1 = new HashSet<Character>();
		HashSet<String> hsatr = new HashSet<>(Arrays.asList(arr)); 
		for(int i =0 ; i < str.length(); i++) {
			hs.add(str.charAt(i));
		}
		for(int i =0 ; i < str1.length(); i++) {
			hs1.add(str1.charAt(i));
		}
		System.out.println(hs);
		System.out.println(hs1);
		System.out.println(hs1.equals(hs));
		System.out.println(hsatr);
		
		
		
		/*
		 * String a1[] = {"aa", "bb"}; String a2[] = {"aa", "bb"};
		 */
		//System.out.println(Arrays.equals(a1, a2));
	}
}
