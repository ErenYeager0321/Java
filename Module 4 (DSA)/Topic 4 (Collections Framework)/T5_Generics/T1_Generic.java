package T5_Generics;
/*
Definition -  Generics Means Using only 1 type of data in Array Or List Or Anywhere like Class Method
  
Standard Definition 
Generics in Java allow you to write code that can work with different types of 
data while keeping it safe and easy to manage. Instead of writing separate code 
for each data type, you can use a single class or method that works for all
types. Generics help catch errors early and make your code more reusable and 
clean.

Let's Understand the Generic Classes and Methods
In Java, you can create generic classes and generic methods that use type 
parameters. Let's dive into both of these concepts.

Advantages of Using Generics
Generics don't just help keep things neat-they make you a better and faster 
coder. Here's how:

• Fewer Mistakes
Generics make sure only the right kind of data is used, so you don't 
accidentally add something that doesn't belong. This prevents
many common errors in your code.

• Write Less, Do More
You can write one method or class and use it for different types of data-like 
having one backpack that works for books, lunch, or a laptop.

• Keep Code Clear and Safe
	With generics, your code becomes easier to understand, and Java helps you 
	avoid problems before the code even runs. It's like
	having a reminder note that says, "Don't mix up your things!"

Let's Understand the Generics with Collections:
	Let's talk about something that will really help you write better Java programs-collections and generics. Think about apps like Uber
	or Swiggy. These apps deal with a lot of data: details of drivers, customers, orders, and payments. To keep all this data organized and
	separate, we need some smart tools. That's where collections and generics come in.
	Collections help you group similar items together (like a list of orders). Generics help you make sure that only the right kind of item
	goes into that group. It's like putting the right label on a container so that nothing wrong gets added by mistake.

Lists
A list is like a simple box where you can store items one after the other. Let's say you want to keep a list of student names:

List<String> studentList = new ArrayList<>();
studentList.add("John");
studentList.add("Alice");
If someone tries to add a number by mistake:

studentList.add(123); // X Java will show an error
That's the power of generics. Since you said this list is for Strings, 
Java won't allow anything else. It's like having a rule: "Only names 
allowed here!"

Queues
A queue is like a line where the first person to come is the first to 
leave-just like people waiting at a movie ticket counter.

Let's say you want to store order numbers in the order they arrive:

Queue<Integer> orderQueue = new LinkedList<>();
orderQueue.add(10);
orderQueue.add(20);

This queue will now only allow numbers. If someone tries to put in a word:

orderQueue.add("Order"); // X Java won't allow it

 */


public class T1_Generic {

}
