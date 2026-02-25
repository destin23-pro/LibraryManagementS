import java.util.ArrayList;
import java.util.List;

public class ActivityStack {

    private List<String> stack = new ArrayList<>();

    // Empiler (push)
    public void push(String activity) {
        stack.add(activity);
    }

    // Dépiler (pop)
    public String pop() {
        if (!stack.isEmpty()) {
            return stack.remove(stack.size() - 1);
        }
        return null;
    }

    // Voir le dernier élément
    public String peek() {
        if (!stack.isEmpty()) {
            return stack.get(stack.size() - 1);
        }
        return null;
    }

    // Afficher toutes les activités
    public void displayActivities() {
        if (stack.isEmpty()) {
            System.out.println("No recent activities.");
            return;
        }

        System.out.println("Recent Activities:");
        for (int i = stack.size() - 1; i >= 0; i--) {
            System.out.println("- " + stack.get(i));
        }
    }
}

