package part1;

class Demo {
    public static void main(String[] args) {
        System.out.println("=== Generic Pair Class Demonstration ===\n");

        // Example 1: String and Integer pair
        System.out.println("1. String-Integer Pair:");
        Pair<String, Integer> nameAge = new Pair<>("Alice", 25);
        System.out.println("Original: " + nameAge);
        System.out.println("Name: " + nameAge.getFirst());
        System.out.println("Age: " + nameAge.getSecond());

        nameAge.setFirst("Bob");
        nameAge.setSecond(30);
        System.out.println("After update: " + nameAge);
        System.out.println();

        // Example 2: Coordinate pair (same types - can swap)
        System.out.println("2. Coordinate Pair (Double, Double):");
        Pair<Double, Double> coordinates = new Pair<>(3.5, 7.2);
        System.out.println("Original coordinates: " + coordinates);

        // Swap the coordinates (x, y) -> (y, x)
        coordinates.swap();
        System.out.println("After swap: " + coordinates);
        System.out.println();

        // Example 3: Using swapped() method for different types
        System.out.println("3. Creating swapped pair with different types:");
        Pair<String, Integer> original = Pair.of("Temperature", 25);
        Pair<Integer, String> swapped = original.swapped();
        System.out.println("Original: " + original);
        System.out.println("Swapped: " + swapped);
        System.out.println();

        // Example 4: Boolean and String pair
        System.out.println("4. Boolean-String Pair:");
        Pair<Boolean, String> status = new Pair<>(true, "Active");
        System.out.println("Status: " + status);
        System.out.println("Is active: " + status.getFirst());
        System.out.println("Description: " + status.getSecond());
        System.out.println();

        // Example 5: Nested pairs
        System.out.println("5. Nested Pairs:");
        Pair<String, String> fullName = new Pair<>("John", "Doe");
        Pair<Pair<String, String>, Integer> personInfo = new Pair<>(fullName, 28);
        System.out.println("Person info: " + personInfo);
        System.out.println("First name: " + personInfo.getFirst().getFirst());
        System.out.println("Last name: " + personInfo.getFirst().getSecond());
        System.out.println("Age: " + personInfo.getSecond());
        System.out.println();

        // Example 6: Equality demonstration
        System.out.println("6. Equality Testing:");
        Pair<String, Integer> pair1 = new Pair<>("Test", 42);
        Pair<String, Integer> pair2 = new Pair<>("Test", 42);
        Pair<String, Integer> pair3 = new Pair<>("Different", 42);

        System.out.println("pair1: " + pair1);
        System.out.println("pair2: " + pair2);
        System.out.println("pair3: " + pair3);
        System.out.println("pair1.equals(pair2): " + pair1.equals(pair2));
        System.out.println("pair1.equals(pair3): " + pair1.equals(pair3));
        System.out.println();

        // Example 7: Using with collections
        System.out.println("7. Using Pairs in Collections:");
        java.util.List<Pair<String, Double>> products = java.util.Arrays.asList(
                new Pair<>("Apple", 1.99),
                new Pair<>("Banana", 0.79),
                new Pair<>("Orange", 2.49)
        );

        System.out.println("Product prices:");
        for (Pair<String, Double> product : products) {
            System.out.println(product.getFirst() + ": $" + product.getSecond());
        }
    }
}