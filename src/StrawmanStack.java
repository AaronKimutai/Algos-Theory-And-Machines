import java.util.NoSuchElementException;
import java.util.Scanner;

public class StrawmanStack {
    private int[] a;
    private int n=0;
    public StrawmanStack(int max){
        a = new int[max];
    }
    public int size(){
        return n;
    }
    public int pop(){
        if(isEmpty()) {
               throw new NoSuchElementException("The stack is empty.");
        }
        return a[--n];
    }
    public void push(int j){
        if(n<a.length) {
            a[n] = j;
            n++;
        }
        else{
            throw new IllegalStateException("The stack is full");
        }
    }
    public boolean isEmpty(){
        return n== 0;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        StrawmanStack st = new StrawmanStack(7);
        while(input.hasNext()) {
                 String value = input.next();
                if (value.equals("-")) {
                    try {
                        System.out.println(st.pop());
                    } catch (NoSuchElementException e) {
                        System.out.println(e.getMessage());
                    }
                } else {
                    try {
                        st.push(Integer.parseInt(value));
                    }catch (IllegalStateException e){
                        System.out.println(e.getMessage());
                    }
                }
        }
    }
}
