package T8_Vector_Stack;
/*
 Key Points to Remember
• Vector grows automatically – you never set its size ahead of time.
• Stack extends Vector and follows LIFO (Last-In-First-Out).
• Both classes are thread-safe by default (they use an internal lock).
• Built-in safety can slow things down when many threads aren't actually competing.
• In new code, developers usually pick ArrayList, LinkedList, or Deque instead.
• If you really need thread safety, wrap a modern list with Collections.synchronizedList() or use concurrent collections such as ConcurrentHashMap.
• Vector and Stack still show up in legacy (old) Java projects, so it's good to recognize them.

Common Interview Questions & Answers:
1. What is a Vector in Java?
Answer:
A Vector is a type of list in Java that can grow or shrink as you add or 
remove items. It also remembers the order you added things and is safe to 
use when many parts of a program are running together.

2. What is a Stack in Java?
Answer:
A Stack is like a pile where the last thing you put in is the first thing you 
take out. It is based on Vector, so it can also grow and handle more than one 
action at a time safely.
 */
public class About {
	
}
