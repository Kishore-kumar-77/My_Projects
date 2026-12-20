
package Password_Strength;

import java.util.ArrayList;
import java.util.List;

public class PasswordAnalyzer {

    public static PasswordResult analyze(String password) {

        int score = 0;
        int poolSize = 0;

        List<String> suggestions = new ArrayList<>();

        boolean uppercase = password.matches("(?s).* [A-Z].*".replace(" ", ""));
        boolean lowercase = password.matches("(?s).*[a-z].*");
        boolean number = password.matches("(?s).*[0-9].*");
        boolean special = password.matches("(?s).*[^a-zA-Z0-9].*");

        // Length checking
        if (password.length() >= 8) {
            score++;
        } else {
            suggestions.add("Use at least 8 characters.");
        }

        if (password.length() >= 12) {
            score++;
        } else {
            suggestions.add("Consider using at least 12 characters.");
        }

        // Character checking
        if (uppercase) {
            score++;
            poolSize += 26;
        } else {
            suggestions.add("Include uppercase letters.");
        }

        if (lowercase) {
            score++;
            poolSize += 26;
        } else {
            suggestions.add("Include lowercase letters.");
        }

        if (number) {
            score++;
            poolSize += 10;
        } else {
            suggestions.add("Include numbers.");
        }

        if (special) {
            score++;
            poolSize += 33;
        } else {
            suggestions.add("Include special characters.");
        }

        // Common password checking
        boolean common = CommonPasswords.isCommon(password);

        if (common) {
            score = 0;
            suggestions.add("Avoid commonly used passwords.");
        }

        // Entropy estimation
        double entropy = 0;

        if (poolSize > 0) {
            entropy = password.length() *
                      (Math.log(poolSize) / Math.log(2));
        }

        // Strength classification
        String strength;

        if (common || password.length() < 8 || score <= 2) {
            strength = "WEAK";
        } else if (score <= 4) {
            strength = "MODERATE";
        } else if (score == 5) {
            strength = "STRONG";
        } else {
            strength = "VERY STRONG";
        }

        return new PasswordResult(
            score,
            entropy,
            strength,
            common,
            suggestions
        );
    }
}
