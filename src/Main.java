public class Main {
    public static void main(String[] args) {
        HashTable table = new HashTable(15);

        for (int i = 0; i < 7; i++) {
            table.insert(new Rhombus());
        }

        System.out.println("До видалення:");
        table.print();

        table.deleteByPerimeter(15);

        System.out.println("\nПісля видалення:");
        table.print();
    }
}