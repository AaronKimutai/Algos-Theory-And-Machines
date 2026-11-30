import java.util.Iterator;
import java.util.NoSuchElementException;

public class Queue<Item> implements Iterable<Item>{
    // a queue has isEmpty, enqueue, dequeue, and peek ops. There is also the view size op
    // it's empty if first is null
    // implement a list as queue-a linked one actually
    // it has nodes
    // we need pointer: first-pointer to the first item, last-pointer to the last element
    // the last element also points to null:to indicate end of list
    // a node has data and pointer to the next thing in line normally called next
    // we can create another class for node or have an inner class
    // for you to iterate through the items of this class the class has to implement the Iterable interface
    private class Node{
        Item item;
        Node next;
    }
    private Node first;
    private Node last;
    private int n;
    // check if empty
    public boolean isEmpty(){
        return first == null;
    }
    // enqueue-adds item to the end of the list
    // first-10-20-30-last-null
    public void enqueue(Item item){
        Node oldLast = last;
        last = new Node();
        last.item = item;
        last.next = null;
        n++;
        if(isEmpty()){
            first = last;
        }
        else{
            oldLast.next = last;
        }
    }
    // dequeue
    // first-10-20-30-40
    public Item dequeue(){
        Item item = first.item;
        first= first.next;
        n--;
        if(isEmpty()){
            last = null;
        }
        return item;
    }
    public int size(){
        return n;
    }
    // for you to implement the Iterable interface you have to override the iterator method
    @Override
    public Iterator<Item>  iterator(){
        return new ListIterator();
    }
    // create the class that iterates
    private class ListIterator implements Iterator<Item>{
        private Node current = first;
        public boolean hasNext(){
            return current != null;
        }
        public Item next(){
            if(!hasNext()){
               throw new NoSuchElementException();
            }
            Item item = current.item;
            current = current.next;
            return item;
        }
    }
    public static void main(String[] args){
        Queue<Integer> numbers = new Queue<>();
        numbers.enqueue(10);
        numbers.enqueue(20);
        numbers.enqueue(30);
        numbers.enqueue(40);
        numbers.enqueue(50);
        numbers.dequeue();
        boolean isEmpty = numbers.isEmpty();
        System.out.println(isEmpty);
        int size = numbers.size();
        System.out.println(size);
        for(int n: numbers){
            System.out.println(n);
        }
    }
}
