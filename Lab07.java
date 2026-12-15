import java.util.Set;

public class Lab07 {
    public static void main(String[] args) {
        Set<String> set = new MyHashSet<>();

        System.out.println("isEmpty (initial): " + set.isEmpty());
        System.out.println("size (initial): " + set.size());

        System.out.println("add A: " + set.add("A"));
        System.out.println("add B: " + set.add("B"));
        System.out.println("add A (dup): " + set.add("A"));
        System.out.println("size after add: " + set.size());
        System.out.println("isEmpty after add: " + set.isEmpty());

        System.out.println("contains B: " + set.contains("B"));
        System.out.println("remove A: " + set.remove("A"));
        System.out.println("remove C (not exist): " + set.remove("C"));
        System.out.println("contains A after remove: " + set.contains("A"));
        System.out.println("size after remove: " + set.size());

        set.add("C");
        set.add("D");
        System.out.print("Elements in set (for-each): ");
        for (String item : set) {
            System.out.print(item + " ");
        }
        System.out.println();

        System.out.println("add null (1st): " + set.add(null));
        System.out.println("add null (2nd): " + set.add(null));
        System.out.println("contains null: " + set.contains(null));
        System.out.println("remove null: " + set.remove(null));

        set.clear();
        System.out.println("size after clear: " + set.size());
        System.out.println("isEmpty after clear: " + set.isEmpty());
    }
}