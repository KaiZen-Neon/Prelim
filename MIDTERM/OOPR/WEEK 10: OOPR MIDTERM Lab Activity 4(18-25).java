
import java.util.Scanner;
import java.time.LocalTime;
import java.time.Duration;
import java.time.format.DateTimeFormatter;

public class machineprob {
    static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("1. Smart Payslip Generator");
            System.out.println("2. Student Tuition Fee Billing System");
            System.out.println("3. Customer Purchase Order with Receipt");
            System.out.println("4. Simple Ticketing System");
            System.out.println("5. Reservation and Billing System");
            System.out.println("6. Car Rental System");
            System.out.println("7. Restaurant Ordering System");
            System.out.println("8. Flower Reservation and Billing System");
            System.out.println("9. KMART Korean Noodles Billing System");
            System.out.println("10. Car and Motorcycle Parking System");
            System.out.println("0. Exit");

            int choice = integer("Choose a system (0-10): ");

            switch (choice) {
                case 1: payslip(); break;
                case 2: studentBilling(); break;
                case 3: purchaseOrder(); break;
                case 4: ticketing(); break;
                case 5: reservation(); break;
                case 6: carRental(); break;
                case 7: restaurant(); break;
                case 8: flowerReservation(); break;
                case 9: kmart(); break;
                case 10: parking(); break;
                case 0:
                    System.out.println("Thank you for using the system!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please select 0 to 10.");
            }
        }
    }

    static String text(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    static int integer(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(text(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Enter a whole number.");
            }
        }
    }

    static double number(String prompt) {
        while (true) {
            try {
                double value = Double.parseDouble(text(prompt));
                if (Double.isFinite(value) && value >= 0) return value;
                System.out.println("Enter a valid non-negative number.");
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }

    static double discount(String prompt) {
        while (true) {
            double d = number(prompt);
            if (d <= 100) return d;
            System.out.println("Discount cannot exceed 100%.");
        }
    }

    static void line() {
        System.out.println("----------------------------------------------");
    }

    static void heading(String title) {
        System.out.println("\n==============================================");
        System.out.println("          " + title);
        System.out.println("==============================================");
    }

    static void money(String label, double amount) {
        System.out.printf("%-30s PHP %,10.2f%n", label, amount);
    }

    static void field(String label, String value) {
        System.out.printf("%-30s %s%n", label, value);
    }

    static void paymentBalance(double due, double paid) {
        if (paid >= due) {
            money("Change", paid - due);
        } else {
            money("Remaining Balance", due - paid);
        }
    }

    static int positiveInt(String prompt) {
        while (true) {
            int n = integer(prompt);
            if (n > 0) return n;
            System.out.println("Enter a number greater than zero.");
        }
    }

    static double itemTotal(int i) {
        System.out.println("\nItem " + i);
        String name = text("Item name: ");
        int qty = positiveInt("Quantity: ");
        double price = number("Price per item: PHP ");
        double total = qty * price;

        System.out.printf(
            "%-20s Qty: %-4d Price: PHP %,.2f Total: PHP %,.2f%n",
            name, qty, price, total
        );

        return total;
    }

    // 1. SMART PAYSLIP GENERATOR
    static void payslip() {
        heading("SMART EMPLOYEE PAYSLIP");

        String name = text("Employee name: ");
        String id = text("Employee ID: ");
        String dept = text("Department: ");
        double salary = number("Basic monthly salary: PHP ");
        String start = text("Payroll start date (YYYY-MM-DD): ");
        String end = text("Payroll end date (YYYY-MM-DD): ");
        String payout = text("Payout date (YYYY-MM-DD): ");

        double regularHours = number("Regular hours worked: ");
        double overtimeHours = number("Overtime hours worked: ");
        double absentDays = number("Number of absent days: ");

        double rice = number("Rice allowance: PHP ");
        double trans = number("Transportation allowance: PHP ");
        double comm = number("Communication allowance: PHP ");

        double sss = number("SSS contribution: PHP ");
        double phil = number("PhilHealth contribution: PHP ");
        double pagibig = number("PAG-IBIG contribution: PHP ");
        double tax = number("Withholding tax: PHP ");
        double other = number("Other deductions: PHP ");

        double hourly = salary / 160;
        double daily = salary / 20;

        double regular = regularHours * hourly;
        double overtime = overtimeHours * (hourly * 1.25);
        double absence = absentDays * daily;
        double allowances = rice + trans + comm;
        double gross = regular + overtime + allowances;

        double deductions = sss + phil + pagibig + tax + other + absence;
        double net = gross - deductions;

        heading("SMART EMPLOYEE PAYSLIP");
        field("Employee Name", name);
        field("Employee ID", id);
        field("Department", dept);
        line();

        field("Pay Period", start + " to " + end);
        field("Payout Date", payout);
        line();

        money("Regular Pay", regular);
        money("Overtime Pay", overtime);
        money("Total Allowances", allowances);
        money("Gross Pay", gross);
        line();

        money("Rice Allowance", rice);
        money("Transportation Allowance", trans);
        money("Communication Allowance", comm);
        line();

        money("SSS", sss);
        money("PhilHealth", phil);
        money("PAG-IBIG", pagibig);
        money("Withholding Tax", tax);
        money("Absence Deduction", absence);
        money("Other Deductions", other);
        money("Total Deductions", deductions);
        line();

        money("NET PAY", net);
        line();
    }

    // 2. STUDENT TUITION BILLING SYSTEM
    static void studentBilling() {
        heading("STUDENT TUITION BILLING SYSTEM");

        String name = text("Student name: ");
        String id = text("Student ID: ");
        String course = text("Course/program: ");
        int year = positiveInt("Year level: ");
        int units = positiveInt("Units enrolled: ");

        double perUnit = number("Tuition fee per unit: PHP ");
        double misc = number("Miscellaneous fee: PHP ");
        double lab = number("Laboratory fee: PHP ");
        double library = number("Library fee: PHP ");
        double other = number("Other fees: PHP ");
        double down = number("Down payment: PHP ");
        double scholarship = number("Scholarship discount amount: PHP ");

        double tuition = units * perUnit;
        double extra = lab + library + other;
        double gross = tuition + misc + extra;
        double net = Math.max(0, gross - scholarship);
        double balance = net - down;

        heading("STUDENT TUITION BILLING STATEMENT");
        field("Student Name", name);
        field("Student ID", id);
        field("Course", course);
        field("Year Level", String.valueOf(year));
        field("Units Enrolled", String.valueOf(units));

        money("Tuition Fee per Unit", perUnit);
        money("Tuition Fee Total", tuition);
        line();

        money("Miscellaneous Fee", misc);
        money("Laboratory Fee", lab);
        money("Library Fee", library);
        money("Other Fees", other);
        money("Gross Total Fee", gross);
        line();

        money("Scholarship Discount", scholarship);
        money("Net Total Fee", net);
        money("Down Payment", down);

        if (balance >= 0) {
            money("Remaining Balance", balance);
        } else {
            money("Excess Payment", -balance);
        }

        line();
    }

    // 3. CUSTOMER PURCHASE ORDER
    static void purchaseOrder() {
        heading("CUSTOMER PURCHASE ORDER");

        String name = text("Customer name: ");
        String id = text("Customer ID: ");
        int count = Math.max(3, positiveInt("Number of items (minimum 3): "));

        double subtotal = 0;

        for (int i = 1; i <= count; i++) {
            subtotal += itemTotal(i);
        }

        double d = discount("Discount percentage: ");
        double paid = number("Amount tendered: PHP ");

        double discountAmount = subtotal * d / 100;
        double due = subtotal - discountAmount;

        heading("CUSTOMER RECEIPT");
        field("Customer Name", name);
        field("Customer ID", id);
        line();

        money("Subtotal", subtotal);
        field("Discount", String.format("%.2f%%", d));
        money("Discount Amount", discountAmount);
        money("Total Amount Due", due);
        money("Amount Tendered", paid);
        paymentBalance(due, paid);
        line();
    }

    // 4. SIMPLE TICKETING SYSTEM
    static void ticketing() {
        heading("SIMPLE TICKETING SYSTEM");

        String name = text("Customer name: ");
        String id = text("Customer ID: ");
        String event = text("Event name: ");
        String type = text("Ticket type (Regular/VIP): ");

        double price = number("Ticket price: PHP ");
        int qty = positiveInt("Number of tickets: ");
        double d = discount("Discount percentage: ");
        double paid = number("Amount tendered: PHP ");

        double total = price * qty;
        double disc = total * d / 100;
        double due = total - disc;

        heading("EVENT TICKET RECEIPT");
        field("Customer Name", name);
        field("Customer ID", id);
        field("Event Name", event);
        field("Ticket Type", type);
        money("Ticket Price", price);
        field("Number of Tickets", String.valueOf(qty));
        money("Total Ticket Cost", total);
        line();

        field("Discount", String.format("%.2f%%", d));
        money("Discount Amount", disc);
        money("Final Amount Due", due);
        money("Amount Tendered", paid);
        paymentBalance(due, paid);
        line();
    }

    // 5. RESERVATION AND BILLING SYSTEM
    static void reservation() {
        heading("SIMPLE RESERVATION AND BILLING");

        String name = text("Customer name: ");
        String id = text("Customer ID: ");
        String type = text("Reservation type (Room/Cottage/Table): ");

        double duration = number("Number of days/hours reserved: ");
        double rate = number("Rate per day/hour: PHP ");
        double food = number("Food charges: PHP ");
        double service = number("Service charges: PHP ");
        double other = number("Other charges: PHP ");
        double d = discount("Discount percentage: ");
        double down = number("Down payment: PHP ");

        double cost = duration * rate;
        double subtotal = cost + food + service + other;
        double disc = subtotal * d / 100;
        double due = subtotal - disc;
        double balance = due - down;

        heading("RESERVATION BILL");
        field("Customer Name", name);
        field("Customer ID", id);
        field("Reservation Type", type);
        field("Duration (days/hours)", String.valueOf(duration));
        money("Rate", rate);
        money("Reservation Cost", cost);
        money("Food Charges", food);
        money("Service Charges", service);
        money("Other Charges", other);
        money("Subtotal", subtotal);
        field("Discount", String.format("%.2f%%", d));
        money("Discount Amount", disc);
        money("Total Bill", due);
        money("Down Payment", down);

        if (balance >= 0) {
            money("Remaining Balance", balance);
        } else {
            money("Excess Payment", -balance);
        }

        line();
    }

    // 6. CAR RENTAL SYSTEM
    static void carRental() {
        heading("CAR RENTAL SYSTEM");

        String name = text("Customer name: ");
        String id = text("Customer ID: ");
        String license = text("Driver's license number: ");
        String type = text("Vehicle type: ");
        String model = text("Vehicle model: ");

        double rate = number("Rental rate per day: PHP ");
        int days = positiveInt("Number of rental days: ");

        String pickup = text("Pickup date (YYYY-MM-DD): ");
        String ret = text("Return date (YYYY-MM-DD): ");

        double insurance = number("Insurance fee: PHP ");
        double fuel = number("Fuel charge: PHP ");
        double other = number("Other charges: PHP ");
        double d = discount("Discount percentage: ");
        double paid = number("Amount paid: PHP ");

        double rental = rate * days;
        double subtotal = rental + insurance + fuel + other;
        double disc = subtotal * d / 100;
        double due = subtotal - disc;

        heading("CAR RENTAL RECEIPT");
        field("Customer Name", name);
        field("Customer ID", id);
        field("Driver's License", license);
        field("Vehicle Type", type);
        field("Vehicle Model", model);
        money("Rate per Day", rate);
        field("Pickup Date", pickup);
        field("Return Date", ret);
        field("Rental Days", String.valueOf(days));
        money("Rental Cost", rental);
        money("Insurance Fee", insurance);
        money("Fuel Charge", fuel);
        money("Other Charges", other);
        money("Subtotal", subtotal);
        field("Discount", String.format("%.2f%%", d));
        money("Discount Amount", disc);
        money("Total Amount Due", due);
        money("Amount Paid", paid);
        paymentBalance(due, paid);
        line();
    }

    // 7. RESTAURANT ORDERING SYSTEM
    static void restaurant() {
        heading("RESTAURANT ORDERING SYSTEM");

        String name = text("Customer name: ");
        String orderType;

        while (true) {
            orderType = text("Order type (Dine-In/Takeout): ");

            if (orderType.equalsIgnoreCase("dine-in")
                    || orderType.equalsIgnoreCase("takeout")) {
                break;
            }

            System.out.println("Enter Dine-In or Takeout.");
        }

        int count = Math.max(3, positiveInt("Number of menu items (minimum 3): "));
        double subtotal = 0;

        for (int i = 1; i <= count; i++) {
            subtotal += itemTotal(i);
        }

        double service = 0;
        double packaging = 0;

        if (orderType.equalsIgnoreCase("dine-in")) {
            service = number("Service charge: PHP ");
        } else {
            packaging = number("Packaging fee: PHP ");
        }

        double d = discount("Discount percentage: ");
        double paid = number("Amount tendered: PHP ");

        double before = subtotal + service + packaging;
        double disc = before * d / 100;
        double due = before - disc;

        heading("RESTAURANT RECEIPT");
        field("Customer Name", name);
        field("Order Type", orderType);
        line();

        money("Subtotal", subtotal);

        if (orderType.equalsIgnoreCase("dine-in")) {
            money("Service Charge", service);
        } else {
            money("Packaging Fee", packaging);
        }

        money("Total Before Discount", before);
        field("Discount", String.format("%.2f%%", d));
        money("Discount Amount", disc);
        money("Total Amount Due", due);
        money("Amount Tendered", paid);
        paymentBalance(due, paid);
        line();
    }

    // 8. FLOWER RESERVATION SYSTEM
    static void flowerReservation() {
        heading("FLOWER RESERVATION SYSTEM");

        String name = text("Customer name: ");
        String id = text("Customer ID: ");
        String contact = text("Contact number: ");
        String flower = text("Flower type: ");
        String arrangement = text("Arrangement type (Bouquet/Vase/Box): ");

        double price = number("Price per arrangement: PHP ");
        int qty = positiveInt("Quantity: ");

        String date = text("Reservation date (YYYY-MM-DD): ");
        String deliveryDate = text("Pickup/delivery date (YYYY-MM-DD): ");

        double delivery = number("Delivery fee: PHP ");
        double custom = number("Customization fee: PHP ");
        double other = number("Other charges: PHP ");
        double d = discount("Discount percentage: ");
        double down = number("Down payment: PHP ");

        double cost = price * qty;
        double subtotal = cost + delivery + custom + other;
        double disc = subtotal * d / 100;
        double due = subtotal - disc;
        double balance = due - down;

        heading("FLOWER RESERVATION RECEIPT");
        field("Customer Name", name);
        field("Customer ID", id);
        field("Contact Number", contact);
        field("Flower Type", flower);
        field("Arrangement Type", arrangement);
        field("Quantity", String.valueOf(qty));
        money("Price per Arrangement", price);
        money("Reservation Cost", cost);
        field("Reservation Date", date);
        field("Pickup/Delivery Date", deliveryDate);
        line();

        money("Delivery Fee", delivery);
        money("Customization Fee", custom);
        money("Other Charges", other);
        money("Subtotal", subtotal);
        field("Discount", String.format("%.2f%%", d));
        money("Discount Amount", disc);
        money("Total Bill", due);
        money("Down Payment", down);

        if (balance >= 0) {
            money("Remaining Balance", balance);
        } else {
            money("Excess Payment", -balance);
        }

        line();
    }

    // 9. KMART KOREAN NOODLES BILLING SYSTEM
    static void kmart() {
        heading("KMART KOREAN NOODLES BILLING");

        String name = text("Customer name: ");
        String id = text("Customer ID: ");
        String contact = text("Contact number: ");
        String product = text("Product name: ");
        String brand = text("Brand: ");

        double price = number("Price per pack: PHP ");
        int qty = positiveInt("Quantity: ");

        double packaging = number("Packaging fee: PHP ");
        double delivery = number("Delivery fee: PHP ");
        double d = discount("Discount percentage: ");
        double paid = number("Cash payment: PHP ");

        double productTotal = price * qty;
        double subtotal = productTotal + packaging + delivery;
        double disc = subtotal * d / 100;
        double due = subtotal - disc;

        heading("KMART PURCHASE RECEIPT");
        field("Customer Name", name);
        field("Customer ID", id);
        field("Contact Number", contact);
        field("Product Name", product);
        field("Brand", brand);
        money("Price per Pack", price);
        field("Quantity", String.valueOf(qty));
        money("Total Product Cost", productTotal);
        money("Packaging Fee", packaging);
        money("Delivery Fee", delivery);
        money("Subtotal", subtotal);
        field("Discount", String.format("%.2f%%", d));
        money("Discount Amount", disc);
        money("Total Bill", due);
        money("Cash Payment", paid);
        paymentBalance(due, paid);
        line();
    }

    // 10. CAR AND MOTORCYCLE PARKING SYSTEM
    static void parking() {
        heading("CAR AND MOTORCYCLE PARKING SYSTEM");

        String name = text("Customer name: ");
        String id = text("Customer ID: ");
        String contact = text("Contact number: ");
        String vehicle = text("Vehicle type (Car/Motorcycle): ");
        String plate = text("Plate number: ");

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm");
        LocalTime entry;
        LocalTime exit;

        while (true) {
            try {
                entry = LocalTime.parse(text("Entry time (HH:MM): "), fmt);
                exit = LocalTime.parse(text("Exit time (HH:MM): "), fmt);
                break;
            } catch (Exception e) {
                System.out.println(
                    "Invalid time. Use 24-hour HH:MM format, e.g. 08:00."
                );
            }
        }

        long minutes = Duration.between(entry, exit).toMinutes();

        // Supports parking that crosses midnight.
        if (minutes < 0) {
            minutes += 24 * 60;
        }

        double hours = minutes / 60.0;
        double rate = number("Hourly rate: PHP ");
        double reservation = number("Reservation fee: PHP ");
        double overnight = number("Overnight fee: PHP ");
        double penalty = number("Penalty fee: PHP ");
        double d = discount("Discount percentage: ");
        double paid = number("Cash payment: PHP ");

        double parkingFee = hours * rate;
        double subtotal = parkingFee + reservation + overnight + penalty;
        double disc = subtotal * d / 100;
        double due = subtotal - disc;

        heading("PARKING RECEIPT");
        field("Customer Name", name);
        field("Customer ID", id);
        field("Contact Number", contact);
        field("Vehicle Type", vehicle);
        field("Plate Number", plate);
        field("Entry Time", entry.toString());
        field("Exit Time", exit.toString());
        field("Total Parking Hours", String.format("%.2f", hours));

        money("Hourly Rate", rate);
        money("Parking Fee", parkingFee);
        money("Reservation Fee", reservation);
        money("Overnight Fee", overnight);
        money("Penalty Fee", penalty);
        money("Subtotal", subtotal);
        field("Discount", String.format("%.2f%%", d));
        money("Discount Amount", disc);
        money("Total Bill", due);
        money("Cash Payment", paid);
        paymentBalance(due, paid);
        line();
    }
}
