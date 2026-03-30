import java.time.LocalDate;                 // For handling dates
import java.time.temporal.ChronoUnit;      // For calculating days between dates
import java.util.*;                        // For Scanner, List, ArrayList

public class ExamStudyPlanner {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);   // Scanner to take user input

        // Ask user to enter exam date
        System.out.print("Enter exam date (YYYY-MM-DD): ");
        LocalDate examDate = LocalDate.parse(sc.nextLine());

        // Get today's date automatically
        LocalDate today = LocalDate.now();

        // Check if exam date is already passed
        if (examDate.isBefore(today)) {
            System.out.println("Exam date already passed!");
            return;   // Stop program
        }

        // Calculate number of days available for study
        long totalDays = ChronoUnit.DAYS.between(today, examDate);

        System.out.println("Days available: " + totalDays);

        // Ask user for number of topics
        System.out.print("Enter number of topics: ");
        int n = sc.nextInt();
        sc.nextLine();  // Consume leftover newline

        // Create a list to store topics
        List<String> topics = new ArrayList<>();

        // Take topic names as input
        System.out.println("Enter topics:");
        for (int i = 0; i < n; i++) {
            topics.add(sc.nextLine());
        }

        // Calculate how many topics to study per day
        int topicsPerDay = (int) Math.ceil((double) n / totalDays);

        System.out.println("\n📅 STUDY PLAN:\n");

        int topicIndex = 0;   // Keeps track of which topic is assigned

        // Loop through each day until exam
        for (int i = 0; i < totalDays; i++) {

            // Calculate current study date
            LocalDate studyDate = today.plusDays(i);

            System.out.println("Date: " + studyDate);

            // Assign topics for the day
            for (int j = 0; j < topicsPerDay && topicIndex < n; j++) {
                System.out.println("  - " + topics.get(topicIndex));
                topicIndex++;   // Move to next topic
            }

            // Print reminder for the day
            System.out.println("  🔔 Reminder: Study today's topics!\n");
        }

        // Check if some topics are left unscheduled
        if (topicIndex < n) {
            System.out.println("⚠️ Some topics couldn't be scheduled. Add more days!");
        }

        sc.close();   // Close scanner to prevent resource leak
    }
}
