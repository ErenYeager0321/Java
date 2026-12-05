package T3_ImmutableString;

public class T2_Reference {
	public static void main(String[] args) {
		String s1 = "Kodnest";
		
		String s2 = s1;// We are not Concating to New Strng Create Nahi Ho Rhi MTlb New Add NAi Banega Purane ka Hi Reference USe krega
		if(s2==s1) {
			System.out.println("References Are Equal");
		}
		else {
			System.out.println("References Are UnEqual");
		}
	}
}
