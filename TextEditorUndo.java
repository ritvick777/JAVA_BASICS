import java.util.*;

public class TextEditorUndo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vector<String> actions = new Vector<>();
        Stack<String> stack = new Stack<>();

        System.out.println("Enter actions (type done to stop):");
        while (sc.hasNextLine()) {
            String action = sc.nextLine();
            if (action.equalsIgnoreCase("done")) {
                break;
            }
            actions.add(action);
        }

        for (String action : actions) {
            stack.push(action);
        }
        System.out.println("Recorded actions: " + actions);

        if (!stack.empty()) {
            System.out.println("Most recent: " + stack.peek());
            System.out.println("Undone: " + stack.pop());
        } else {
            System.out.println("Nothing to undo.");
        }

        System.out.print("Enter a new action: ");
        stack.push(sc.nextLine());

        System.out.print("Enter action to search: ");
        int position = stack.search(sc.nextLine());
        if (position == -1) {
            System.out.println("Action not found.");
        } else {
            System.out.println("Found at position " + position + " from top.");
        }

        System.out.println("Is stack empty: " + stack.empty());
        System.out.println("Final Stack: " + stack);
        System.out.println("Original Vector: " + actions);
    }
}
