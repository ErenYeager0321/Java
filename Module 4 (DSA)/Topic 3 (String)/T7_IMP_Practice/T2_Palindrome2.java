package T7_IMP_Practice;
import java.util.Scanner;

public class T2_Palindrome2 {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = scan.next();
		System.out.println("ORIGINAL STRING : "+str);

		@SuppressWarnings("unused")
		StringBuffer sb = new StringBuffer(str);
//		sb.reverse();
//		String str2= new String(sb);
//	Or	String str2= new String(sb.reverse()); 
//		System.out.println("REVERSED STRING : "+str2); Or
		String rev ="";
		for (int i = str.length(); i < 0; i++) {
			rev = rev + str.charAt(i);
		}
		System.out.println("REVERSED STRING : "+rev);

		if(str.equals(rev)) {
			System.out.println("String is palindrome");
		}
		else {
			System.out.println("String is not palindrome");
		}
		scan.close();
	}
}
