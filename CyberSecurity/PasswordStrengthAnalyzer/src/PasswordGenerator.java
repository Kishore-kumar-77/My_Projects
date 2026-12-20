
package Password_Strength;

import java.security.SecureRandom;

public class PasswordGenerator {

    private static final SecureRandom random = new SecureRandom();

    private static final String UPPER =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    private static final String LOWER =
        "abcdefghijklmnopqrstuvwxyz";

    private static final String NUMBERS =
        "0123456789";

    private static final String SYMBOLS =
        "!@#$%^&*()-_=+";

    private static final String ALL =
        UPPER + LOWER + NUMBERS + SYMBOLS;

    public static String generate(int length) {

        if (length < 12 || length > 128) {
            throw new IllegalArgumentException(
                "Length must be between 12 and 128."
            );
        }

        StringBuilder password = new StringBuilder();

        // Guarantee at least one character from each group
        password.append(randomChar(UPPER));
        password.append(randomChar(LOWER));
        password.append(randomChar(NUMBERS));
        password.append(randomChar(SYMBOLS));

        // Fill remaining positions
        while (password.length() < length) {
            password.append(randomChar(ALL));
        }

        // Shuffle characters securely
        char[] chars = password.toString().toCharArray();

        for (int i = chars.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);

            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }

        return new String(chars);
    }

    private static char randomChar(String characters) {
        return characters.charAt(
            random.nextInt(characters.length())
        );
    }
}
