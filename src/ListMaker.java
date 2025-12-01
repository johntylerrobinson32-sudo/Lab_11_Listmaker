import java.util.ArrayList;

public class ListMaker {

    // Your list of lines
    private static ArrayList<String> list = new ArrayList<>();

    public static void main(String[] args) {
        menuLoop(); // start the menu
    }

    // Menu loop
    private static void menuLoop() {
        boolean keepGoing = true;

        while (keepGoing) {
            displayMenu();
            String choice = SafeInput.getRegExString("Enter your choice: ", "[AaDdIiPpQq]");

            switch (choice.toUpperCase()) {
                case "A":
                    addItem();
                    break;
                case "D":
                    deleteItem();
                    break;
                case "I":
                    insertItem();
                    break;
                case "P":
                    printList();
                    break;
                case "Q":
                    keepGoing = !SafeInput.getYNConfirm("Are you sure you want to quit? (Y/N): ");
                    if (!keepGoing) {
                        System.out.println("Goodbye!");
                    }
                    break;
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\nCurrent List:");
        printList();
        System.out.println("\nMenu Options:");
        System.out.println("A – Add an item");
        System.out.println("D – Delete an item");
        System.out.println("I – Insert an item");
        System.out.println("P – Print the list");
        System.out.println("Q – Quit the program");
    }

    private static void addItem() {
        String item = SafeInput.getNonZeroLengthString("Enter item to add: ");
        list.add(item);
        System.out.println("Item added to the end of the list.");
    }

    private static void deleteItem() {
        if (list.isEmpty()) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }
        printListNumbered();
        int index = SafeInput.getRangedInt("Enter item number to delete: ", 1, list.size()) - 1;
        String removed = list.remove(index);
        System.out.println("Removed: " + removed);
    }

    private static void insertItem() {
        int index = SafeInput.getRangedInt("Enter position to insert: ", 1, list.size() + 1) - 1;
        String item = SafeInput.getNonZeroLengthString("Enter item to insert: ");
        list.add(index, item);
        System.out.println("Item inserted at position " + (index + 1));
    }

    private static void printList() {
        if (list.isEmpty()) {
            System.out.println("[List is empty]");
        } else {
            for (String item : list) {
                System.out.println(item);
            }
        }
    }

    private static void printListNumbered() {
        if (list.isEmpty()) {
            System.out.println("[List is empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ": " + list.get(i));
            }
        }
    }
}


