// Simple Java practice by Divyashree S
public class StudentMarks {

    public static void main(String[] args) {
        String[] names = {"Arun", "Meena", "Karthik", "Priya"};
        int[] marks = {85, 92, 74, 88};

        int total = 0;
        int highest = marks[0];
        String topper = names[0];

        for (int i = 0; i < marks.length; i++) {
            total += marks[i];
            if (marks[i] > highest) {
                highest = marks[i];
                topper = names[i];
            }
        }

        double average = (double) total / marks.length;

        System.out.println("Total marks: " + total);
        System.out.println("Average marks: " + average);
        System.out.println("Topper: " + topper + " (" + highest + ")");
    }
}
