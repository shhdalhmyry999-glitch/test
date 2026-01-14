package Stack;

public class Main {
    public static void main (String[] args) {

        LinkedStack<Integer> lstack = new LinkedStack();
        lstack.push(10);
        lstack.push(20);
        lstack.push(30);
        lstack.push(40);
        lstack.push(50);
        System.out.println("the top is = "+lstack.top());

        while (!lstack.isEmpty()){
            System.out.println("element removed : "+lstack.pop());
        }

    }
}
