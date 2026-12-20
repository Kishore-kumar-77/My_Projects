package Password_Strength;

import java.util.Set;

public class CommonPasswords {

    private static final Set<String> COMMON = Set.of(
        "password",
        "12345678",
        "123456789",
        "22222222",
        "admin@123",
        "letmein@1",
        "welcome",
        "password123",
        "abc123",
        "11111111"
    );

    public static boolean isCommon(String password) {
        return COMMON.contains(password.toLowerCase());
    }
}