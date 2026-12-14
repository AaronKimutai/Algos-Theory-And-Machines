import java.util.NoSuchElementException;
import java.util.Iterator;
public class Stack<Item>  implements Iterable<Item>{
    private Node top;
    private Node bottom;
    private int n;
    private class Node{
        Item item;
        Node next;
    }
    public boolean isEmpty(){
        return top == null;
    }
    public int size(){
        return n;
    }
    public void push(Item item){
        Node oldtop = top;
        top = new Node();
        top.item = item;
        top.next = oldtop;
        if(oldtop == null){
            bottom = top;
        }
        n++;
    }
    public Item pop(){
        if(isEmpty()){
           throw new NoSuchElementException();
        }
        Item item = top.item;
        top = top.next;
        n--;
        return item;
    }
    public Item peek(){
        if(isEmpty()){
            throw new NoSuchElementException();
        }
       return top.item;
    }
    @Override
    public Iterator<Item> iterator(){
        return new ListIterator();
    }
    private class ListIterator implements Iterator<Item>{
        private Node current = top;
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
        Stack<Integer> st = new Stack<>();
        st.push(50);
        st.push(40);
        st.push(30);
        st.push(20);
        st.push(10);
        int n = st.pop();
        System.out.println("The element removed from the stack is: "+n);
        int topItem = st.peek();
        System.out.println("The element at the top of the stack is: "+topItem);
        int size = st.size();
        System.out.println("The stack has "+size+" items");
        for(int i: st){
            System.out.println(i);
        }
    }
}
