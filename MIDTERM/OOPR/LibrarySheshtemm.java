import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String name = "";

        while (true) {
            try {
                System.out.print("Please enter your name: ");
                name = scan.nextLine().trim();
                if (name.isEmpty()) throw new IllegalArgumentException("Name cannot be left empty.");
                if (!name.matches("[a-zA-Z\\s]+")) throw new IllegalArgumentException("Name must only contain letters and spaces (no numbers or symbols).");
                break;
            } catch (Exception e) {
                System.out.println("[Error] " + e.getMessage() + "\n");
            }
        }

        boolean keepRunning = true;
        while (keepRunning) {
            System.out.println("\n=== Welcome " + name + "! ===\n");
            
            int total = 0;
            int read = 0;
            LocalDate issue = null;
            LocalDate today = LocalDate.now();
            LocalDate due = null;
            String rawIssueInput = "";

            while (true) {
                try {
                    System.out.print("How many pages does the book have? ");
                    String totalStr = scan.nextLine().trim();
                    if (!totalStr.matches("\\d+")) throw new IllegalArgumentException("Total pages must be a positive whole number (no letters or decimals).");
                    total = Integer.parseInt(totalStr);
                    if (total <= 0) throw new IllegalArgumentException("Total pages must be greater than 0.");
                    break;
                } catch (Exception e) {
                    System.out.println("[Error] " + e.getMessage() + "\n");
                }
            }

            while (true) {
                try {
                    System.out.print("How many pages have you read? ");
                    String readStr = scan.nextLine().trim();
                    if (!readStr.matches("\\d+")) throw new IllegalArgumentException("Pages read must be a non-negative whole number (no letters or decimals).");
                    read = Integer.parseInt(readStr);
                    if (read > total) throw new IllegalArgumentException("Pages read cannot be greater than the total book pages (" + total + ").");
                    break;
                } catch (Exception e) {
                    System.out.println("[Error] " + e.getMessage() + "\n");
                }
            }

            while (true) {
                try {
                    System.out.print("Enter Issue Date (e.g., 10/08/26): ");
                    rawIssueInput = scan.nextLine().trim();
                    issue = parseFlexibleDate(rawIssueInput);
                    break;
                } catch (Exception e) {
                    System.out.println("[Error] " + e.getMessage() + "\n");
                }
            }

            while (true) {
                try {
                    System.out.print("Enter Due Date (e.g., must be after " + rawIssueInput + "): ");
                    due = parseFlexibleDate(scan.nextLine());
                    if (due.isBefore(issue)) throw new IllegalArgumentException("Due date cannot be before the issue date (" + rawIssueInput + ").");
                    break;
                } catch (Exception e) {
                    System.out.println("[Error] " + e.getMessage() + "\n");
                }
            }

            System.out.println("\n--- RESULTS ---");
            System.out.printf("Today's Date: %s%n", today);
            System.out.printf("Issue Date: %s%n", issue);
            System.out.printf("Due Date: %s%n", due);
            System.out.printf("You have read %.0f%% of the book.%n", ((double) read / total) * 100);

            if (due.isBefore(today)) {
                long daysOverdue = ChronoUnit.DAYS.between(due, today);
                System.out.printf("STATUS: OVERDUE! This book is overdue by %d day(s).%n", daysOverdue);
                System.out.println("You should read as much as possible to return it immediately.");
            } else {
                long daysRemaining = ChronoUnit.DAYS.between(today, due);
                long perDay = (daysRemaining > 0) ? (long) Math.ceil((double) (total - read) / daysRemaining) : (total - read);
                System.out.printf("You have %d days remaining to return the book.%n", daysRemaining);
                System.out.printf("You should read %d pages per day.%n", perDay);
            }

            System.out.print("\nDo you want to calculate another book? (y/n): ");
            String choice = scan.nextLine().trim().toLowerCase();
            if (!choice.equals("y") && !choice.equals("yes")) {
                keepRunning = false;
                System.out.println("\nThank you for using the Library System, " + name + "! Goodbye.");
            } else {
                System.out.println("\n--------------------------------------------------\n");
            }
        }
    }

    private static LocalDate parseFlexibleDate(String input) {
        String[] parts = input.replaceAll("[^0-9]+", " ").trim().split(" ");
        if (parts.length != 3 || parts[0].isEmpty()) {
            throw new IllegalArgumentException("Date format must include 3 groups of numbers (Month, Day, Year).");
        }
        try {
            int month = Integer.parseInt(parts[0]);
            int day = Integer.parseInt(parts[1]);
            int year = Integer.parseInt(parts[2]);
            if (year < 100) year += 2000;
            return LocalDate.of(year, month, day);
        } catch (Exception e) {
            throw new IllegalArgumentException("Please enter a valid structural calendar date sequence.");
        }
    }
}
