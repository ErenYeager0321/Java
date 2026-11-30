package U11_Map_HashMap;
/*
 *HashMap Is Not Part Of Collections*
 *HashMap - It COntains (Key Value) Key Mans Jisme Value Ho , Ex. IndiaMap Has Bhopal Key And Value Is Something 
 *Value Can Be Same In 2 Keys , But Key Cant Be Same , If A New Key with Same name So the Value will be Replaced with the new one  
*A HashMap is a collection in Java that stores data in the form of Key-
Value pairs.
	
In simple words, HashMap stores one value against a unique key, just like
a dictionary stores a word and its meaning.
  
  
Ex.-1. Real-life example of HashMap
Think about your college student records.
Roll Number (Key)	Student Name (Value)
	101					Devesh
	102					Rahul
  
 * Standard Definition
HashMap is a class in Java, part of the java.util package. It implements the Map
interface and stores data as key-value pairs. Keys must be unique, but values can be
duplicated. Internally, it uses a hash table to make operations like add, search, and delete
very fast.

In Simple Terms
Imagine you have a box with small compartments. Each compartment has a number written on it,
like 101 or 102. Inside each one, you keep a card with a restaurant's name.

So if someone asks, "What's in 102?", you don't check every compartment - you just go straight
to 102 and pull out the name.

That's how HashMap works. You give it a number (or name), and it gives you back the
information linked to it - quickly and easily.

Key Features of HashMap
1. Keys must be different
In a HashMap, every key must be unique. If you try to add the same key again, it won't give an
error - it'll simply update the old value with the new one.

2. No fixed order
HashMap doesn't remember the order in which you added things. You might add items in one
order, but when you check the data, the order might be completely different - and that's
normal.

3. It allows nulls
You can store one null key (meaning no key at all), and you can also store multiple null
values.

4. It's really fast
HashMap is made for speed. Whether you're adding something, checking if it exists, or
removing it - it does the job quickly, even if the data is large.

5. Not safe for multi-threading
If two parts of your program try to use the same HashMap at the same time, things can go
wrong. So if you're using it in multi-threaded code, you'll need to add some safety measures
on your own.
 */
public class About {

}
