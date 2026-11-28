import java.util.HashMap;

class StudentMarksHashMap {
    public static void main(String[] args) {
        HashMap<String, Integer> marks = new HashMap<>();

        marks.put("Arun", 85);
        marks.put("Priya", 90);
        marks.put("Kumar", 78);

        System.out.println("Arun's Marks: " + marks.get("Arun"));
        System.out.println("All Marks: " + marks);
    }
}