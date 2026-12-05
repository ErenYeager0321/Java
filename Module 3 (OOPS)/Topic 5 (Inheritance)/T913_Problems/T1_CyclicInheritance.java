package T913_Problems;
/*
Cyclic inheritance is not permitted in Java because it creates an infinite inheritance loop.
What is cyclic inheritance?
Cyclic inheritance occurs when a class or interface inherits from itself, either directly or indirectly.

1. Direct cyclic inheritance (not allowed)
class A extends A {

}


Here, class A is trying to inherit from itself. Java doesn't allow this because a class cannot be its own parent.

2. Indirect cyclic inheritance (not allowed)
class A extends B {

}

class B extends A {

}


Here the inheritance chain becomes:

A → B → A → B → A → B → ...

So Java cannot determine a proper parent-child hierarchy.
Why is it prohibited?
- It creates an infinite inheritance chain.
- It makes the class hierarchy ambiguous.
- It can cause problems in determining inherited members, methods, and constructors.
- Java requires a clear inheritance hierarchy.
*/
public class T1_CyclicInheritance {

}
