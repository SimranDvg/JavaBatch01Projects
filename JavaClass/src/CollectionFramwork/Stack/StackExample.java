package CollectionFramwork.Stack;

import java.util.*;

public class StackExample
{
    //methods of Stack
    //push() which is used to insert the element
    //pop() which is used to delete the element from the top
    //peek() get the element from the top
    // isEmpty() check the stack is empty
    //search() which is used to search the element which will return index of the element

    public static void main(String[] args)
    {
        Stack st = new Stack();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);

        System.out.println("The stack is getting popped :"+st.pop());
        System.out.println("The stack is getting popped :"+st.pop());
        System.out.println("The stack is getting popped :"+st.peek());
        System.out.println("The stack is getting popped :"+st.search(10)); //
        System.out.println("The stack is getting popped :"+st.search(50)); // -1
        System.out.println("The stack is getting popped :"+st.isEmpty());
        System.out.println("The stack is getting popped :"+st);
    }
}
