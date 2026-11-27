package T8_AL_LL_VectorComparison;
/*
 1. ArrayList - For Quick Access
What it is:
An ArrayList is like that strong bookshelf. It keeps items in order, and you 
can quickly go to any one of them by their
position-like saying, "Give me the 3rd item."

How it works:
It stores items in one long row (like a shelf), and if it fills up, it quietly creates a bigger shelf behind the scenes and moves
everything there.

Good for:
* Looking at items using their number (like the 5th task in a list).
* Lists that don't change too often (mostly reading, not editing).

Disadvantages
* Slow to insert or delete items in the middle or beginning, because others need to move.
* Not safe if many parts of the program are changing the list at the same time. You need to add safety manually if
needed.
		*IMP*
Things to remember:
* Adding new items at the end is fast.
* Adding or removing items in the middle is slower because other items need to shift to make space.
 
2. LinkedList - For Lots of Changes
What it is:
A LinkedList is like that soft storage box. You can easily put things in or 
take things out from anywhere.

How it works:
Instead of one big row, it connects each item like a chain-each piece knows 
who comes next and who came before.

Good for:
* When you often add or remove items, especially from the middle or ends.
* Building things like to-do lists, waiting lines, or playlists where items move around.

Disadvantages
* Slow to find items by position (e.g., the 50th item), because it has to go one by one.
* Uses more memory because each item stores two extra pointers (next and previous).

Things to remember:
* It's easy to change, but slow to find a specific item (like the 10th one), because it must go step by step.
* It uses a bit more memory because each item stores extra info about what comes before and after it.

3. Vector - For Safety When Many Users Are Involved
What it is:
Vector is like a locked cupboard. It works like an ArrayList, but only one person can use it at a time.

How it works:
Every time someone adds, removes, or checks something, it locks itself so nothing else can happen at the same time. This keeps things safe in busy programs.

Good for:
* Old projects that already use Vector.
* When your program has many parts running at once and using the same list.

Disadvantages
* Slower than ArrayList, because it locks itself every time you read or change something.
* Considered an older tool-not used much in modern Java projects.
* Newer options offer better performance and more control.

Things to remember:
* It's safe, but slower than ArrayList because of the locks.
* In most new programs, it's better to use ArrayList and add safety only if you need it.
 
 */
public class About {
	
}
