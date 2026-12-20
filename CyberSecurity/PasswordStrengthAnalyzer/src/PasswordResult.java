
package Password_Strength;

import java.util.List;

public class PasswordResult {

    private final int score;
    private final double entropy;
    private final String strength;
    private final boolean common;
    private final List<String> suggestions;

    public PasswordResult(
        int score,
        double entropy,
        String strength,
        boolean common,
        List<String> suggestions
    ) {
        this.score = score;
        this.entropy = entropy;
        this.strength = strength;
        this.common = common;
        this.suggestions = List.copyOf(suggestions);
    }

    public int getScore() {
        return score;
    }

    public double getEntropy() {
        return entropy;
    }

    public String getStrength() {
        return strength;
    }

    public boolean isCommon() {
        return common;
    }

    public List<String> getSuggestions() {
        return suggestions;
    }

    public void display() {

        System.out.println("\n========== ANALYSIS REPORT ==========");

        System.out.println("Score       : " + score + "/6");
        System.out.printf("Entropy     : %.2f bits%n", entropy);
        System.out.println("Strength    : " + strength);
        System.out.println("Common      : " + (common ? "YES" : "NO"));

        System.out.println("\nSecurity Recommendations:");

        if (suggestions.isEmpty()) {
            System.out.println("No basic improvements suggested.");
        } else {
            for (String suggestion : suggestions) {
                System.out.println("- " + suggestion);
            }
        }

        System.out.println("=====================================");
    }
}
