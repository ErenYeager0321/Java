package T6_ConcatenationMethods;
/*
* In Java, StringBuffer and StringBuilder are classes used to create and modify strings.
They are similar to String, but the main difference is that String is immutable, whereas StringBuffer and
StringBuilder are mutable(Can Be Changed).
 */
public class T1_StringBuffer {
	public static void main(String[] args) {
		StringBuffer sbf = new StringBuffer("Natsuki");
		System.out.println(sbf);
		sbf.append(" Subaru ");
		System.out.println(sbf);
		
		StringBuilder sb = new StringBuilder("Subaru");
		System.out.println(sb);
		sb.append(" Natsuki");
		System.out.println(sb);
	}
}
