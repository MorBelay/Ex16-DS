// מגישים: בלייב מור וחיים אשרף
// כיתה : 50.5

import unit4.collectionsLib.*;

public class Ex16 {


public static void main(String[] args) {

    Stack<Integer> s = new Stack<Integer>();

    s.push(1);
    s.push(2);
    s.push(3);

    System.out.println("Original stack:");
    System.out.println(s);

    moveBottomToTop(s);

    System.out.println("After moving bottom to top:");
    System.out.println(s);
}


    // IN: A non-empty stack of integers.
    // OUT: Moves the bottom element to the top of the stack.
    // סיבוכיות: O(n)
    public static void moveBottomToTop(Stack<Integer> s) {

        Stack<Integer> temp = new Stack<Integer>();
        int num = 0;

        while (!s.isEmpty()) {
            num = s.pop();

            if (!s.isEmpty()) {
                temp.push(num);
            }
        }

        while (!temp.isEmpty()) {
            s.push(temp.pop());
        }

        s.push(num);
    }
}