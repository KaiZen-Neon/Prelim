import java.util.Scanner;

// PROGRAM 1A: VOWEL OR CONSONANT - IF ELSE
class Program1A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a letter: ");
        char c = Character.toLowerCase(sc.next().charAt(0));

        if ("aeiou".indexOf(c) >= 0)
            System.out.println("VOWEL");
        else if (c >= 'a' && c <= 'z')
            System.out.println("CONSONANT");
        else
            System.out.println("Invalid input");
    }
}

// PROGRAM 1B: VOWEL OR CONSONANT - SWITCH
class Program1B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a letter: ");
        char c = Character.toLowerCase(sc.next().charAt(0));

        switch (c) {
            case 'a': case 'e': case 'i': case 'o': case 'u':
                System.out.println("VOWEL");
                break;
            default:
                if (c >= 'a' && c <= 'z')
                    System.out.println("CONSONANT");
                else
                    System.out.println("Invalid input");
        }
    }
}

// PROGRAM 2A: DATE - IF ELSE
class Program2A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month, day, year: ");
        int m = sc.nextInt(), d = sc.nextInt(), y = sc.nextInt();
        String[] months = {"", "January", "February", "March", "April",
            "May", "June", "July", "August", "September", "October",
            "November", "December"};
        if (m >= 1 && m <= 12)
            System.out.println(months[m] + " " + d + ", " + y);
        else
            System.out.println("Invalid month");
    }
}

// PROGRAM 2B: DATE - SWITCH
class Program2B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month, day, year: ");
        int m = sc.nextInt(), d = sc.nextInt(), y = sc.nextInt();
        String month;
        switch (m) {
            case 1: month = "January"; break;
            case 2: month = "February"; break;
            case 3: month = "March"; break;
            case 4: month = "April"; break;
            case 5: month = "May"; break;
            case 6: month = "June"; break;
            case 7: month = "July"; break;
            case 8: month = "August"; break;
            case 9: month = "September"; break;
            case 10: month = "October"; break;
            case 11: month = "November"; break;
            case 12: month = "December"; break;
            default: month = "";
        }
        if (month.isEmpty())
            System.out.println("Invalid month");
        else
            System.out.println(month + " " + d + ", " + y);
    }
}

// PROGRAM 3: TEMPERATURE
class Program3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperature: ");
        double temp = sc.nextDouble();
        if (temp < 0)
            System.out.println("ICE");
        else if (temp <= 100)
            System.out.println("WATER");
        else
            System.out.println("STEAM");
    }
}

// PROGRAM 4: AIRCRAFT CLASSIFICATION
class Program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter speed in km/h: ");
        double speed = sc.nextDouble();
        System.out.print("Enter length in meters: ");
        double length = sc.nextDouble();

        if (speed > 1100 && length > 52)
            System.out.println("Civilian aircraft");
        else if (speed <= 1100)
            System.out.println("It's a bird");
        else
            System.out.println("Military aircraft");
    }
}

// PROGRAM 5A: SHIP CLASS - IF ELSE
class Program5A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter class ID: ");
        char id = Character.toUpperCase(sc.next().charAt(0));
        if (id == 'B') System.out.println("Battleship");
        else if (id == 'C') System.out.println("Cruiser");
        else if (id == 'D') System.out.println("Destroyer");
        else if (id == 'F') System.out.println("Frigate");
        else System.out.println("Invalid class ID");
    }
}

// PROGRAM 5B: SHIP CLASS - SWITCH
class Program5B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter class ID: ");
        char id = Character.toUpperCase(sc.next().charAt(0));
        switch (id) {
            case 'B': System.out.println("Battleship"); break;
            case 'C': System.out.println("Cruiser"); break;
            case 'D': System.out.println("Destroyer"); break;
            case 'F': System.out.println("Frigate"); break;
            default: System.out.println("Invalid class ID");
        }
    }
}

// PROGRAM 6: EARTHQUAKE DAMAGE
class Program6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Richter scale: ");
        double n = sc.nextDouble();
        if (n < 5.0) System.out.println("Little or no damage");
        else if (n < 5.5) System.out.println("Some damage");
        else if (n < 6.5) System.out.println("Serious damage");
        else if (n < 7.5) System.out.println("Disaster");
        else System.out.println("Catastrophe");
    }
}

// PROGRAM 7: NUMBER TO WORDS
class Program7 {
    static String[] ones = {"zero", "one", "two", "three", "four",
        "five", "six", "seven", "eight", "nine", "ten", "eleven",
        "twelve", "thirteen", "fourteen", "fifteen", "sixteen",
        "seventeen", "eighteen", "nineteen"};
    static String[] tens = {"", "", "twenty", "thirty", "forty",
        "fifty", "sixty", "seventy", "eighty", "ninety"};

    static String words(int n) {
        if (n < 20) return ones[n];
        if (n < 100)
            return tens[n / 10] + (n % 10 == 0 ? "" : " " + ones[n % 10]);
        if (n < 1000)
            return ones[n / 100] + " hundred"
                + (n % 100 == 0 ? "" : " " + words(n % 100));
        return "three thousand".equals("") ? "" :
            (n == 3000 ? "three thousand" :
            "one thousand" + (n % 1000 == 0 ? "" : " " + words(n % 1000)));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n >= 0 && n <= 3000) System.out.println(words(n));
        else System.out.println("Out of range");
    }
}

// PROGRAM 8: ROMAN NUMERALS
class Program8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n < 1 || n > 3000) {
            System.out.println("Out of range");
            return;
        }
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40,
            10, 9, 5, 4, 1};
        String[] roman = {"M", "CM", "D", "CD", "C", "XC", "L",
            "XL", "X", "IX", "V", "IV", "I"};
        String result = "";
        for (int i = 0; i < values.length; i++) {
            while (n >= values[i]) {
                result += roman[i];
                n -= values[i];
            }
        }
        System.out.println(result);
    }
}

// PROGRAM 9: TUITION FEE
class Program9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter tuition fee: ");
        double fee = sc.nextDouble();
        System.out.println("Press 1 for Cash, 2 for Two-Installment, 3 for Three-Installment");
        System.out.print("Enter mode of payment: ");
        int mode = sc.nextInt();

        if (mode == 1) fee *= 0.90;
        else if (mode == 2) fee *= 0.95;
        else if (mode == 3) fee *= 1.10;
        else {
            System.out.println("Invalid mode");
            return;
        }
        System.out.printf("Your total tuition fee is: %.2f%n", fee);
    }
}

// PROGRAM 10: GRADE EQUIVALENT
class Program10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter percentile grade: ");
        int g = sc.nextInt();
        if (g >= 98 && g <= 100) System.out.println("1.00");
        else if (g >= 95 && g <= 97) System.out.println("1.25");
        else if (g >= 92 && g <= 94) System.out.println("1.50");
        else if (g >= 89 && g <= 91) System.out.println("1.75");
        else if (g >= 85 && g <= 88) System.out.println("2.00");
        else if (g >= 82 && g <= 84) System.out.println("2.25");
        else if (g >= 80 && g <= 81) System.out.println("2.50");
        else if (g >= 77 && g <= 79) System.out.println("2.75");
        else if (g >= 75 && g <= 76) System.out.println("3.00");
        else System.out.println("Out-of-Range");
    }
}

// PROGRAM 11: SEQUENCE NUMBERS AND SQUARES
class Program11A {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++)
            System.out.println(i + "\t" + i * i);
    }
}
class Program11B {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 5) {
            System.out.println(i + "\t" + i * i);
            i++;
        }
    }
}
class Program11C {
    public static void main(String[] args) {
        int i = 1;
        do {
            System.out.println(i + "\t" + i * i);
            i++;
        } while (i <= 5);
    }
}

// PROGRAM 12: ALTERNATE SEQUENCE
class Program12A {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++)
            System.out.print(i + ", " + (6 - i) + ", ");
    }
}
class Program12B {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 5) {
            System.out.print(i + ", " + (6 - i) + ", ");
            i++;
        }
    }
}
class Program12C {
    public static void main(String[] args) {
        int i = 1;
        do {
            System.out.print(i + ", " + (6 - i) + ", ");
            i++;
        } while (i <= 5);
    }
}

// PROGRAM 13: REVERSE ALTERNATE SEQUENCE
class Program13A {
    public static void main(String[] args) {
        for (int i = 5; i >= 1; i--)
            System.out.print(i + ", " + (6 - i) + ", ");
    }
}
class Program13B {
    public static void main(String[] args) {
        int i = 5;
        while (i >= 1) {
            System.out.print(i + ", " + (6 - i) + ", ");
            i--;
        }
    }
}
class Program13C {
    public static void main(String[] args) {
        int i = 5;
        do {
            System.out.print(i + ", " + (6 - i) + ", ");
            i--;
        } while (i >= 1);
    }
}

// PROGRAM 14: FACTORIAL
class Program14A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a no.: ");
        int n = sc.nextInt();
        long f = 1;
        for (int i = 1; i <= n; i++) f *= i;
        System.out.println("Factorial value: " + f);
    }
}
class Program14B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a no.: ");
        int n = sc.nextInt(), i = 1;
        long f = 1;
        while (i <= n) { f *= i; i++; }
        System.out.println("Factorial value: " + f);
    }
}
class Program14C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a no.: ");
        int n = sc.nextInt(), i = 1;
        long f = 1;
        if (n < 0) { System.out.println("Invalid number"); return; }
        do {
            if (i > n) break;
            f *= i++;
        } while (i <= n);
        System.out.println("Factorial value: " + f);
    }
}

// PROGRAM 15: FIBONACCI SEQUENCE
class Program15A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a no.: ");
        int n = sc.nextInt(), a = 1, b = 1;
        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            int c = a + b; a = b; b = c;
        }
    }
}
class Program15B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a no.: ");
        int n = sc.nextInt(), a = 1, b = 1, i = 1;
        while (i <= n) {
            System.out.print(a + " ");
            int c = a + b; a = b; b = c; i++;
        }
    }
}
class Program15C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a no.: ");
        int n = sc.nextInt(), a = 1, b = 1, i = 1;
        if (n <= 0) return;
        do {
            System.out.print(a + " ");
            int c = a + b; a = b; b = c; i++;
        } while (i <= n);
    }
}

// PROGRAM 16: POWER VALUE
class Program16A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base no.: ");
        int base = sc.nextInt();
        System.out.print("Enter exponent no.: ");
        int exp = sc.nextInt();
        long result = 1;
        for (int i = 1; i <= exp; i++) result *= base;
        System.out.println("Power value: " + result);
    }
}
class Program16B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base no.: ");
        int base = sc.nextInt();
        System.out.print("Enter exponent no.: ");
        int exp = sc.nextInt(), i = 1;
        long result = 1;
        while (i <= exp) { result *= base; i++; }
        System.out.println("Power value: " + result);
    }
}
class Program16C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base no.: ");
        int base = sc.nextInt();
        System.out.print("Enter exponent no.: ");
        int exp = sc.nextInt(), i = 1;
        long result = 1;
        if (exp < 1) {
            System.out.println(exp == 0 ? 1 : "Invalid exponent");
            return;
        }
        do { result *= base; i++; } while (i <= exp);
        System.out.println("Power value: " + result);
    }
}

// PROGRAM 17: SUM OF SQUARES FROM 1 TO N
class Program17A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt(), sum = 0;
        for (int i = 1; i <= n; i++) sum += i * i;
        System.out.println("Sum: " + sum);
    }
}
class Program17B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt(), i = 1, sum = 0;
        while (i <= n) { sum += i * i; i++; }
        System.out.println("Sum: " + sum);
    }
}
class Program17C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt(), i = 1, sum = 0;
        if (n < 1) { System.out.println("Sum: 0"); return; }
        do { sum += i * i; i++; } while (i <= n);
        System.out.println("Sum: " + sum);
    }
}

// PROGRAM 18: SUM OF SEQUENCE NUMBERS
class Program18A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt(), sum = 0;
        for (int i = 1; i <= n; i++) sum += i;
        System.out.println("Sum: " + sum);
    }
}
class Program18B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt(), i = 1, sum = 0;
        while (i <= n) { sum += i; i++; }
        System.out.println("Sum: " + sum);
    }
}
class Program18C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt(), i = 1, sum = 0;
        if (n < 1) { System.out.println("Sum: 0"); return; }
        do { sum += i; i++; } while (i <= n);
        System.out.println("Sum: " + sum);
    }
}

// PROGRAM 19: REVERSE A NUMBER
class Program19A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt(), rev = 0;
        for (; n != 0; n /= 10) rev = rev * 10 + n % 10;
        System.out.println("Reverse number: " + rev);
    }
}
class Program19B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt(), rev = 0;
        while (n != 0) { rev = rev * 10 + n % 10; n /= 10; }
        System.out.println("Reverse number: " + rev);
    }
}
class Program19C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt(), rev = 0;
        if (n == 0) { System.out.println("Reverse number: 0"); return; }
        do { rev = rev * 10 + n % 10; n /= 10; } while (n != 0);
        System.out.println("Reverse number: " + rev);
    }
}

// PROGRAM 20: SUM OF POWERS FROM 1 TO N
class Program20A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            long p = 1;
            for (int j = 1; j <= i; j++) p *= i;
            sum += p;
        }
        System.out.println("Sum: " + sum);
    }
}
class Program20B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt(), i = 1;
        long sum = 0;
        while (i <= n) {
            long p = 1;
            int j = 1;
            while (j <= i) { p *= i; j++; }
            sum += p; i++;
        }
        System.out.println("Sum: " + sum);
    }
}
class Program20C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt(), i = 1;
        long sum = 0;
        if (n < 1) { System.out.println("Sum: 0"); return; }
        do {
            long p = 1;
            int j = 1;
            do { p *= i; j++; } while (j <= i);
            sum += p; i++;
        } while (i <= n);
        System.out.println("Sum: " + sum);
    }
}

// PROGRAM 21: RIGHT-ANGLE TRIANGLE USING ASTERISKS
class Program21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
    }
}

// PROGRAM 22: FLOYD'S TRIANGLE
class Program22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int n = sc.nextInt(), num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++)
                System.out.print(num++ + " ");
            System.out.println();
        }
    }
}

// PROGRAM 23: PYRAMID USING ASTERISKS
class Program23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = i; j < n; j++) System.out.print(" ");
            for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
            System.out.println();
        }
    }
}

// PROGRAM 24: PYRAMID WITH REPEATED ROW NUMBERS
class Program24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = i; j < n; j++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print(i + " ");
            System.out.println();
        }
    }
}

// PROGRAM 25: PYRAMID WITH ASTERISKS
class Program25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = i; j < n; j++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }
    }
}

// PROGRAM 26: PYRAMID WITH NUMBERS INCREASED BY 1
class Program26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int n = sc.nextInt(), num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = i; j < n; j++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print(num++ + " ");
            System.out.println();
        }
    }
}

// PROGRAM 27: RIGHT-ANGLE TRIANGLE WITH INCREASING NUMBERS
class Program27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int n = sc.nextInt(), num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print(num++ + " ");
            System.out.println();
        }
    }
}

// PROGRAM 28: RIGHT-ANGLE TRIANGLE WITH REPEATED NUMBERS
class Program28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print(i + " ");
            System.out.println();
        }
    }
}

// PROGRAM 29: RIGHT-ANGLE TRIANGLE WITH NUMBERS
class Program29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print(j + " ");
            System.out.println();
        }
    }
}

// PROGRAM 30: DIAMOND PATTERN
class Program30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter half-height: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = i; j < n; j++) System.out.print(" ");
            for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int j = i; j < n; j++) System.out.print(" ");
            for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
            System.out.println();
        }
    }
}

// PROGRAM 31: NUMBER PATTERN WITH 1 AT BOTH ENDS
class Program31 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if (j == 1 || j == i)
                    System.out.print("1 ");
                else
                    System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
