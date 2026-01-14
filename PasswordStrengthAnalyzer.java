import java.util.*;
import java.util.regex.Pattern;

public class PasswordStrengthAnalyzer {

    static List<String> commonPasswords = Arrays.asList(
        "password", "123456", "qwerty", "admin", "letmein"
    );

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        int score = calculateScore(password);
        score -= checkCommonPassword(password);
        score -= checkRepeatedChars(password);

        if (score < 0) score = 0;

        System.out.println("\nPassword Strength Report");
        System.out.println("------------------------");
        System.out.println("Score: " + score + "/100");
        System.out.println("Strength: " + getStrength(score));

        showSuggestions(password);
        sc.close();
    }

    static int calculateScore(String password) {
        int score = 0;

        if (password.length() >= 8) score += 20;
        if (Pattern.compile("[A-Z]").matcher(password).find()) score += 20;
        if (Pattern.compile("[a-z]").matcher(password).find()) score += 20;
        if (Pattern.compile("[0-9]").matcher(password).find()) score += 20;
        if (Pattern.compile("[^a-zA-Z0-9]").matcher(password).find()) score += 20;

        return score;
    }

    static int checkCommonPassword(String password) {
        if (commonPasswords.contains(password.toLowerCase())) {
            System.out.println("⚠ Warning: Commonly used password detected");
            return 20;
        }
        return 0;
    }

    static int checkRepeatedChars(String password) {
        for (int i = 0; i < password.length() - 2; i++) {
            if (password.charAt(i) == password.charAt(i + 1) &&
                password.charAt(i) == password.charAt(i + 2)) {
                System.out.println("⚠ Warning: Repeated characters detected");
                return 10;
            }
        }
        return 0;
    }

    static String getStrength(int score) {
        if (score >= 71) return "STRONG";
        else if (score >= 41) return "MEDIUM";
        else return "WEAK";
    }

    static void showSuggestions(String password) {
        System.out.println("\nSuggestions:");

        boolean weak = false;

        if (password.length() < 8) {
            System.out.println("- Use at least 8 characters");
            weak = true;
        }
        if (!Pattern.compile("[A-Z]").matcher(password).find()) {
            System.out.println("- Add uppercase letters");
            weak = true;
        }
        if (!Pattern.compile("[a-z]").matcher(password).find()) {
            System.out.println("- Add lowercase letters");
            weak = true;
        }
        if (!Pattern.compile("[0-9]").matcher(password).find()) {
            System.out.println("- Add digits");
            weak = true;
        }
        if (!Pattern.compile("[^a-zA-Z0-9]").matcher(password).find()) {
            System.out.println("- Add special characters");
            weak = true;
        }

        if (!weak) {
            System.out.println("✔ Password structure is good");
        }
    }
}
