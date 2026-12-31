import java.util.LinkedList;

public class CustomerQueue {
    public static void main(String[] args) {
        LinkedList<String> queue = new LinkedList<>();
        queue.add("Arun");
        queue.add("Banu");
        queue.add("Charan");
        queue.add("Divya");
        System.out.println("Queue: " + queue);

        queue.addFirst("Esha");
        System.out.println("After addFirst: " + queue);

        queue.addLast("Farhan");
        System.out.println("After addLast: " + queue);

        System.out.println("First customer: " + queue.peekFirst());
        System.out.println("Last customer: " + queue.peekLast());

        System.out.println("Served: " + queue.poll());
        System.out.println("After poll: " + queue);

        if (!queue.isEmpty()) {
            System.out.println("Removed last: " + queue.removeLast());
            System.out.println("After removeLast: " + queue);
        } else {
            System.out.println("Queue is empty.");
        }

        System.out.println("Is Charan present: " + queue.contains("Charan"));
        System.out.println("Remaining customers: " + queue);
        System.out.println("Is queue empty: " + queue.isEmpty());
    }
}
