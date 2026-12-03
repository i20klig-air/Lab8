package Lab8;

/**
 * Implements a generic stack.  
 * 
 * @author (Ilan Kligerman)
 * @version (12/3/2026)
 */
public class Stack<E> implements StackInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;

    public Stack()
    {
        head = null;
    }

    //add the required methods here
    public void push (E element)
    {
        Node toAdd = new Node(element, null);
        if (head == null) 
        {
            head = toAdd;
        } else {
            Node finger = head;
            while (finger.next != null)
            {
                finger = finger.next;
            }
            finger.next = toAdd;
        }
    }

    public E pop()
    {
        Node finger = head;
        Node thumb = head;
        while (finger.next != null)
        {
            thumb = finger;
            finger = finger.next;
        }
        thumb.next = null;
        return finger.value;
    }
}
