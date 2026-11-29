/**
 * Name Surname: Furkan Bozkurt
 * Date: 23.11.2026
 */
package exercise1;

public class Stack {
    private Node top;

    public Stack() {
        top = null;
    }

    //Add a new page to the stack
    public void push(String value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    //Remove the top page
    public String pop() {
        if (isEmpty()) {
            return null;
        }

        String value = top.data;
        top = top.next;
        return value;
    }

    //Return the top page
    public String peek() {
        if (isEmpty()) {
            return null;
        }

        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = top;

        while (current != null) {
            System.out.print(current.data);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }
}
