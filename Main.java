import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayStack<String> names = new ArrayStack<>(6);

        // Push elements
        names.push("sadia");
        names.push("mohamed");
        names.push("shire");
        names.push("JUST");
        names.push("0613511682");
        names.push("C1230445");

        System.out.println("Stack elements:");
        names.displayMessage();

        // Pop one element
        System.out.println("\nAfter popping one element:");
        names.pop();
        names.displayMessage();

        // Peek top element
        System.out.println("\nPeek element: " + names.peek());
        System.out.println("Number of elements: " + names.size());
        System.out.println("Is stack empty? " + names.isEmpty());

        // Search test
        System.out.println("\n===== Search Test =====");
        System.out.print("Enter element to search: ");
        String searchItem = input.nextLine();

        if (names.search(searchItem)) {
            System.out.println("Element '" + searchItem + "' found in the stack (true).");
        } else {
            System.out.println("Element '" + searchItem + "' not found in the stack (false).");
        }

        input.close();
    }
}
