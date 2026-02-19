import java.util.ArrayList;

class Student {
    int id;
}

class GCExample {
    @Override
    protected void finalize() throws Throwable {
        System.out.println("Object removed by Garbage Collector");
    }
}

public class garbage {

    // Used to demonstrate memory leak
    static ArrayList<Object> list = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("===== 1️⃣ Heap vs Stack =====");

        int x = 10; // Stack memory
        Student s1 = new Student(); // Object in Heap
        s1.id = 101;

        System.out.println("Stack variable x = " + x);
        System.out.println("Heap object Student id = " + s1.id);

        displayMethod();

        System.out.println("\n===== 2️⃣ Garbage Collector =====");

        GCExample obj = new GCExample();
        obj = null; // Eligible for GC
        System.gc(); // Request GC

        System.out.println("\n===== 3️⃣ Class Loader =====");

        ClassLoader loader = garbage.class.getClassLoader();
        System.out.println("Application ClassLoader: " + loader);

        System.out.println("Bootstrap ClassLoader (String class): "
                + String.class.getClassLoader());

        System.out.println("\n===== 4️⃣ Memory Leak Example =====");

        for (int i = 0; i < 5; i++) {
            list.add(new Object()); // Objects stored in static list
        }

        System.out.println("Objects stored in static list (GC cannot remove)");

        System.out.println("\n===== 5️⃣ String Constant Pool =====");

        String str1 = "Java";
        String str2 = "Java";
        System.out.println("str1 == str2 : " + (str1 == str2)); // true

        String str3 = new String("Java");
        System.out.println("str1 == str3 : " + (str1 == str3)); // false

        String str4 = str3.intern();
        System.out.println("str1 == str4 : " + (str1 == str4)); // true
    }

    static void displayMethod() {
        int y = 20; // Stack memory
        System.out.println("Inside display method, y = " + y);
    }
}
