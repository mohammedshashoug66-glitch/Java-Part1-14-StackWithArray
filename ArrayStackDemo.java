public class ArrayStackDemo {
    private final int[] stack;
    private int top = -1;
    public ArrayStackDemo(int size) { stack = new int[size]; }
    public void push(int v) { if (top < stack.length - 1) stack[++top] = v; }
    public int pop() { return top >= 0 ? stack[top--] : -1; }
    public int peek() { return top >= 0 ? stack[top] : -1; }
    public static void main(String[] args) {
        ArrayStackDemo s = new ArrayStackDemo(5);
        s.push(10);
        s.push(20);
        System.out.println("Top: " + s.peek());
        System.out.println("Popped: " + s.pop());
    }
}
