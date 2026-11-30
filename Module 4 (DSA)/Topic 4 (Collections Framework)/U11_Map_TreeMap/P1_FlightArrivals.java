package U11_Map_TreeMap;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

/*
Your Task:
Implement a flight arrival tracker using TreeMap. The system should:
1. Add flight schedules with their names and arrival times.
2. Retrieve a flight's name by providing its arrival time.
3. Remove flight records if canceled.
4. Display all flight schedules in ascending order of time.

Input Format:
1. First Line: An integer n indicating the number of tm.
2. Next n Lines: Each line contains the flight name and arrival time (HH format, space-separated).
3. Next Line: An arrival time to retrieve the corresponding flight.
4. Next Line: An arrival time to remove the corresponding flight.

Sample Input:
3
Indigo 10:30
SpiceJet 09:15
AirIndia 12:00
09:15
10:30

Sample Output:
Added: Indigo at 10:30
Added: SpiceJet at 09:15
Added: AirIndia at 12:00
Flight at 09:15: SpiceJet
Flight removed: Indigo at 10:30
09:15 -> SpiceJet
12:00 -> AirIndia
 */
public class P1_FlightArrivals {
	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		System.out.println("Enter No. Of AirLines");
		int n = sc.nextInt();
		
		TreeMap<String, String> tm = new TreeMap<String, String>();
		for (int i = 0; i < n; i++) {
			String airline = sc.next();
			String time = sc.next();
			tm.put(airline, time);
			System.out.println("Added: " + airline + " at " + time);
		}
		
		// Retrieve flight by arrival time
		System.out.println("Enter Flight ArrivalTime For Flight Name");
		String searchTime = sc.next();
		
		if(tm.containsKey(searchTime)) {
			System.out.println("Flight at " + searchTime + ": " + tm.get(searchTime));
		} else {
			System.out.println("No flight found at " + searchTime);
		}
		
		// Remove flight by arrival time
		System.out.println("Enter Flight Time To Remove That Flight");
		String removeTime = sc.next();
		if (tm.containsKey(removeTime)) {
			String removedAirline = tm.remove(removeTime);
			System.out.println("Flight removed: " + removedAirline + " at " + removeTime);
		} else {
			System.out.println("No flight found at " + removeTime);
		}

		// Print all tm in chronological order
		for (Map.Entry<String, String> entry : tm.entrySet()) {
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
		sc.close();
	}
}
