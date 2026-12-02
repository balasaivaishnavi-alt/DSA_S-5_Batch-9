import java.util.Scanner;

class MessVoice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int taste = 0;
        int rice = 0;
        int spice = 0;
        int quality = 0;
        int positive = 0;
        int negative = 0;

        System.out.println("========================================");
        System.out.println("       MESSVOICE FEEDBACK ANALYZER");
        System.out.println("========================================");

        System.out.print("Enter number of feedback entries: ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= n; i++) {
            System.out.print("Feedback " + i + ": ");
            String feedback = sc.nextLine().toLowerCase();

            if (feedback.contains("tasty") || feedback.contains("taste")) {
                taste++;
            }

            if (feedback.contains("rice")) {
                rice++;
            }

            if (feedback.contains("spicy")) {
                spice++;
            }

            if (feedback.contains("quality")) {
                quality++;
            }

            if (feedback.contains("good") || feedback.contains("tasty")) {
                positive++;
            }

            if (feedback.contains("cold") ||
                feedback.contains("spicy") ||
                feedback.contains("properly")) {
                negative++;
            }
        }

        System.out.println("\n========================================");
        System.out.println("          FEEDBACK ANALYSIS");
        System.out.println("========================================");

        System.out.println("Total Feedback Analyzed : " + n);
        System.out.println("Taste Feedback          : " + taste);
        System.out.println("Rice Quality            : " + rice);
        System.out.println("Spice Level             : " + spice);
        System.out.println("Food Quality            : " + quality);
        System.out.println("Positive Feedback       : " + positive);
        System.out.println("Negative Feedback       : " + negative);

        System.out.println("\n========================================");
        System.out.println("       SUMMARY OF FEEDBACK");
        System.out.println("========================================");

        System.out.println("Students liked the food taste and quality.");
        System.out.println("Some students reported issues with rice");
        System.out.println("temperature, cooking and spice level.");

        System.out.println("========================================");

        sc.close();
    }
}