public class Main {
    public static void main(String[] args) {
        // 1. Data types and variables
        String studentName = "Alex";
        double passMark = 50.0;
        boolean isActive = true;

        // 2. Arrays & 3. Loops (for, while, do-while)
        int[] marks = {72, 64, 85, 49, 90};
        int sum = 0;

        // for loop using marks.length
        for (int i = 0; i < marks.length; i++) {
            sum += marks[i]; // Assignment & arithmetic operators
        }

        // while loop
        int count = 0;
        while (count < 1) {
            System.out.println("Calculating results for " + studentName + "...");
            count++;
        }

        // do-while loop
        int attempts = 0;
        do {
            attempts++;
        } while (attempts < 1);

        // 4. Operators & 5. Control structures (if-else)
        double avg = (double) sum / marks.length;
        System.out.println("Average: " + avg);

        if (isActive && avg >= passMark) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

        // Control structure (switch)
        int category = (int) avg / 10;
        switch (category) {
            case 9:
            case 8:
            case 7:
                System.out.println("Grade: A");
                break;
            case 6:
                System.out.println("Grade: B");
                break;
            default:
                System.out.println("Grade: C or below");
                break;
        }
    }
}
