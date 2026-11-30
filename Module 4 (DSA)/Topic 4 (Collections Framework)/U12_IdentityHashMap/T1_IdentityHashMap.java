package U12_IdentityHashMap;
/*
*IdentityHashMap Is Similar To Hashing Alg But It Doesnt Check the Content Of the key
 it checks the Address of the Object.
• When you want to keep track of the exact object, even if it looks the same as
  another one.
• When your program needs to treat two similar-looking things as different,
  because they're not the same in memory.

*What is IdentityHashMap?
IdentityHashMap is a map that doesn't check keys based on content, like other 
maps. Instead, it compares keys by identity — using == instead of .equals().
That means two objects that look exactly the same are still considered 
different if they're different in memory.

When Would You Use It?
* When you want to keep track of the exact object, even if it looks the same as another one
* When your program needs to treat two similar-looking things as different, because they're not the same in memory
* When you're saving some extra info or settings for a specific object — and you don't want it to get mixed up with others that look similar

IdentityHashMap
1. Reference-Based Comparison: Compares keys with == instead of equals(), meaning only identical instances match.
2. Unique Instance Handling: It ignores equals() and hashCode(), focusing on object identity.
3. Not Thread-Safe: If different parts of your program try to use the same map at the same time, things can go wrong. You'll need to add some extra steps to handle that safely.
 
public class IdentityHashMapExample {
	public static void main(String[] args) {
	Map<String, String> restaurantMap = new IdentityHashMap<>();
	String restaurant1 = new String("Burger Haven");
	String restaurant2 = new String("Burger Haven");
	
	restaurantMap.put(restaurant1, "Rating: 4.5");
	restaurantMap.put(restaurant2, "Rating: 4.7");
	
	System.out.println("IdentityHashMap: " + restaurantMap);
	}
}
 
 */
import java.util.*;

class User {
	int uid;
	String name;
	
	User(int uid, String name) {
	this.uid = uid;
	this.name = name;
	}
}

public class T1_IdentityHashMap {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Create a WeakHashMap to store session tokens
		// TODO: Add session tokens based on input
		// TODO: Check if a token exists
		// TODO: Print all active session tokens
		System.out.println("Enter No. Of Tokens");
		int n = sc.nextInt();
		WeakHashMap<Integer, String> whm = new WeakHashMap<>();
		for (int i = 0; i < n; i++) {
			System.out.println("Enter Token No. And Session String");
			int token = sc.nextInt();
			String session = sc.next();
			whm.put(token, session);
			System.out.println("Added token: " + token + " -> " + session);
		}
		
		System.out.println("Enter a token ID to check:");
		int id = sc.nextInt();
		System.out.println("Token " + id + " exists: " + whm.containsKey(id));
		
		System.out.println("All Active Session Tokens:");
		for (Map.Entry<Integer, String> entry : whm.entrySet()) {
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
		
		// ======================================
		// IdentityHashMap Section
		// ======================================
		
		System.out.println("Enter the number of users:");
		int n1 = sc.nextInt();
		IdentityHashMap<User, String> users = new IdentityHashMap<>();
		
		// Cache to reuse same User object if data is same
		Map<String, User> cache = new HashMap<>();
		List<User> userlist = new ArrayList<>();
		for (int i = 0; i < n1; i++) {
			int uid = sc.nextInt();
			String name = sc.next();
			String key = uid + "." + name;
			User u;
			
			// Reuse object if same data already exists
			if (cache.containsKey(key)) {
				u = cache.get(key);
			} 
			else {
				u = new User(uid, name);
				cache.put(key, u);
			}
			users.put(u, name);
			userlist.add(u);
			System.out.println("Added user: " + uid + " -> " + name);
		}
		
		// Compare all users for reference equality
		boolean foundIdentical = false;
		for (int i = 0; i < userlist.size(); i++) {
			for (int j = i + 1; j < userlist.size(); j++) {
				if (userlist.get(i) == userlist.get(j)) {
					foundIdentical = true;
				}
			}
		}
		System.out.println("Are the two users with the same data identical? " + foundIdentical);
		sc.close();
	}
}
