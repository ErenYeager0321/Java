package T2_StringComparison;

public class T1_Comparison4 {
	public static void main(String[] args) {
			String s1 = "Rama";
			String s2 = "Sita";
			String s3 = "Rama"+"Sita"; // if we concatenate 2 Strings so it will be also created in StringPool thats why here refrences are equal
			String s4 = "Rama"+"Sita";
/*
  Yes, you are creating a new String value for s3 by concatenating two 
  String literals(Values), but you are not concatenating the variables s1 and s2. Isliye diff Ref hoga s1 and s3 ka aur s3 s4 ka same ref and content.
 */
			
			
		if(s1==s2) {// Both are Diff Strings Thats why Unequal , Isliye s3 bhi diff hoga
			System.out.println("References Are Equal");
		}
		else {
			System.out.println("References Are Unequal");
		}	
			
		if(s3==s4) {// s3 and s4 are created inside Strngpool where duplicates not allowed thats why s4 took ther ref of s3
			System.out.println("References Are Equal");
		}
		else {
			System.out.println("References Are Unequal");
		}
			
		if(s3.equals(s4)) {
			System.out.println("Strings Are Equal");
		}
		else {
			System.out.println("Strings Are Not Equal");
		}
	}
}
