package T11_Practice;

import java.util.HashSet; 
import java.util.Scanner;
import java.util.Set;
/*
*Sliding Window Logic
- Move right forward to check each character.
- If the character is already in the Set, remove characters from the left using left.
- Add the current character to the Set.
- Calculate the current window length using right - left + 1.
- Update maxLen if the current length is greater.

Input:  pwwkew
Output: 3
The longest substring can be wke or kew, both having length 3.
 */
public class P9_LongestSubstring {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		// TODO: Ask user for input string
		// TODO: Find length of longest substring without repeating characters
		// TODO: Print the length
		String s = sc.nextLine().toLowerCase();
		Set<Character> set = new HashSet<>();/*This Set stores the characters of the current substring.
set.add('a');
set.add('b');
set.add('c');
Set contains:
[a, b, c]
If you try:
set.add('a');
again, it will not store another a, because HashSet does not allow duplicates.
*/		int left = 0, maxLen = 0;

		for (int right = 0; right < s.length(); right++) {//left = starting position , right = ending position
			while (set.contains(s.charAt(right))) {//Checks whether the character already exists in the Set
				set.remove(s.charAt(left));//Remove the leftmost character Means Newer Chae will be Added And the one which existed would be deleted
				left++;//Moves the starting position one step forward.
/*
Why use while?
If the current character is already present, we need to remove characters from the left side until the duplicate disappears.

For "abcabcbb"
Current substring:
abc

Now the next character is a, which is already present.

We remove the leftmost character:
Remove a

Set becomes:
[b, c]
*/
			}
			set.add(s.charAt(right));
			maxLen = Math.max(maxLen, right - left + 1);
/*
Why right - left + 1?
Suppose:
left = 1
right = 3

The substring indexes are:
1, 2, 3

Number of characters:
3 - 1 + 1 = 3

We add 1 because indexes start from 0.
 */
		}

		System.out.println("The length of the longest substring without repeating characters is: " + maxLen);
		sc.close();	
/*
Right	Character	Current substring	Length	maxLen
0	a	a	1	1
1	b	ab	2	2
2	c	abc	3	3
3	a	bca	3	3
4	b	cab	3	3
5	c	abc	3	3
6	b	cb	2	3
7	b	b	1	3
newer char adds and previous gets deleted
 */
		
/*
public class Main {
    public static void main(String[] args) {
        String s = "abcabcbb";
        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            String temp = "";
            for (int j = i; j < s.length(); j++) {
                if (temp.contains("" + s.charAt(j))) {
                    break;
                }
                temp = temp + s.charAt(j);
                if (temp.length() > max) {
                    max = temp.length();
                }
            }
        }
        System.out.println("Longest Substring Length: " + max);
    }
}
		 */
		}
}
