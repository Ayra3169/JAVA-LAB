
import java.util.ArrayList;
import java.util.LinkedList;

class ListOperationsDemo {
    public static void main(String[] args) {

        // 1. ArrayList Operations
        ArrayList<String> fruits = new ArrayList<>();

        // Adding elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Orange");

        System.out.println("ArrayList: " + fruits);

        // Removing an element
        fruits.remove("Banana");
        System.out.println("After Removal: " + fruits);

        // Searching an element
        if (fruits.contains("Mango")) {
            System.out.println("Mango found in ArrayList");
        } else {
            System.out.println("Mango not found");
        }

        // Accessing an element
        System.out.println("Element at index 1: " + fruits.get(1));

        // Size of ArrayList
        System.out.println("ArrayList Size: " + fruits.size());


        // 2. LinkedList Operations
        LinkedList<String> animals = new LinkedList<>();

        // Adding elements
        animals.add("Dog");
        animals.add("Cat");
        animals.add("Lion");

        System.out.println("\nLinkedList: " + animals);

        // Adding at first and last positions
        animals.addFirst("Tiger");
        animals.addLast("Elephant");

        System.out.println("After Adding: " + animals);

        // Removing elements
        animals.removeFirst();
        animals.removeLast();

        System.out.println("After Removing: " + animals);

        // Searching an element
        System.out.println("Is Cat present? " + animals.contains("Cat"));

        // Accessing first and last elements
        System.out.println("First Element: " + animals.getFirst());
        System.out.println("Last Element: " + animals.getLast());

    }
}

