package T913_Problems;
/*
The Diamond Problem is a different problem related to multiple inheritance.

It occurs when a class inherits the same method or property from two 
different parent classes, creating ambiguity about which parent's method
 should be inherited.

Imagine:
- A has a method show().
- B inherits from A.
- C inherits from A.
- D inherits from both B and C.
Now, when D calls show(), a question arises:

Which show() method should D inherit — from B or C?

This ambiguity is called the Diamond Problem.
Example (conceptually)
class A {
    void show() {
        System.out.println("A");
    }
}

class B extends A { }

class C extends A { }

// Java doesn't allow this:
class D extends B, C { }


Java doesn't allow multiple inheritance of classes, which helps avoid this 
ambiguity.

However, Java does allow multiple inheritance through interfaces, and it 
resolves conflicting default methods by requiring the implementing class 
to override the method.
*/
public class T2_DiamondShape {

}
