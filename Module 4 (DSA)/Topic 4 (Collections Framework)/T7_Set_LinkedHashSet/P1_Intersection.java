package T7_Set_LinkedHashSet;
import java.util.*;

public class P1_Intersection {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Read the number of attendees for the first event (n1)
		// TODO: Create a LinkedHashSet to store the attendee names for the first event
		// TODO: Read the number of attendees for the second event (n2)
		// TODO: Create a LinkedHashSet to store the attendee names for the second event
		// TODO: Find the common attendees between both events
		// TODO: Print the common attendees or "No common attendees" if none
		int n = sc.nextInt();
		LinkedHashSet<String> hs = new LinkedHashSet<>();
		for(int i=0; i<n; i++) {
			hs.add(sc.next());
		}

		int n1 = sc.nextInt();
		LinkedHashSet<String> hs1 = new LinkedHashSet<>();
		for(int i=0; i<n1; i++) {
			hs1.add(sc.next());
		}

		LinkedHashSet<String> hs2 = new LinkedHashSet<>(hs);
		hs2.retainAll(hs1);
		if(hs2.isEmpty()) {
			System.out.println("No common attendees");
		} 
		else {
			System.out.println("Common attendees:");
			for(String x: hs2) {
				System.out.println(x+ " ");
			}
		}
		sc.close();
	}
}
