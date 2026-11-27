package T3_Collection;

public class About {
/*
 * 							<<Iterable>>
								  ^
							<<Collection>>
Collection Has these four
				<<Set>> Has these
				   ^	
		AbstractSet 		SortedSet
		HashSet				NavigableSet
		LinkedHashSet		TreeSet

				<<List>>
					^
				AbstractList
				    ^
		ArrayList		LinkedList
		
				<<Deque>>
					^
		LinkedList		ArrayDeque
			
				<<Queue>>
					^
				AbstractQueue
					^
		ArrayDeque		PriorityQueue


1. List
Definition:
A List is an ordered collection (or sequence) of elements where duplicates 
are allowed. Elements in a list are indexed, which means you can access 
them by their position in the list.

In Simple terms:
Think of a List like a bookshelf. You can place books in a specific order, 
and you can go back to any book by referring to its position on the shelf.

Example in Java:
* ArrayList, LinkedList
Simple Explanation:
Imagine creating a playlist on Spotify. You add songs one after another, 
and the order matters because you want to listen to your favorite song first. 
The songs are stored in the order you added them, and you can access any song 
based on its position in the playlist.

2. Set
Definition:
A Set is a collection that doesn't allow duplicate elements. It's used when 
you want to store unique values, and the order of elements may not be important.

In Simple terms:
A Set is like a shoe rack where no two shoes of the same type are allowed. 
Once you've added a pair of shoes, you can't add the same pair again.

Example in Java:
* HashSet, TreeSet
Simple Explanation:
Think of it like collecting movie tickets—each ticket is unique. 
You can't have two tickets for the same movie at the same time.

3. Queue
Definition:
A Queue is a collection where elements are processed in the order they were 
added—first in, first out (FIFO). It's used when you want to manage tasks 
in a specific sequence.

In Simple terms:
A Queue is like standing in line at a movie theater. The first person to get 
in line is the first person to get served.

Example in Java:
* PriorityQueue
Simple Explanation:
Think of a checkout line at an online store like Amazon. The first order 
placed is the first order processed, and so on. No cutting in line!

 */
}
