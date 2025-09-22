// File: SecurePassword.java
// This class stores a password and checks how strong it is
public class SecurePassword {

    private final String password;   // the password text itself

    // Constructor – save the password we pass in
    public SecurePassword(String password) {
        this.password = password;
    }

    // Figure out what type of character it is:
    // 1 = uppercase, 2 = lowercase, 3 = number, 4 = symbol
    private int getCharType(char c) {
        if (Character.isUpperCase(c)) return 1;
        if (Character.isLowerCase(c)) return 2;
        if (Character.isDigit(c)) return 3;
        return 4; // symbols or anything else
    }

    // Count how many different character types and length bonuses the password has
    public int getStrengthScore() {
        boolean hasUpper = false, hasLower = false, hasDigit = false, hasSymbol = false;

        // Check each character and mark which types are present
        for (char c : password.toCharArray()) {
            switch (getCharType(c)) {
                case 1 -> hasUpper = true;
                case 2 -> hasLower = true;
                case 3 -> hasDigit = true;
                case 4 -> hasSymbol = true;
            }
        }

        // Give points for each type and extra points for longer length
        int score = 0;
        if (hasUpper) score++;
        if (hasLower) score++;
        if (hasDigit) score++;
        if (hasSymbol) score++;
        if (password.length() >= 8) score++;
        if (password.length() >= 16) score++;

        return score;
    }

    // Return a friendly message about how strong the password is
    public String getStrengthMessage() {
        int score = getStrengthScore();
        if (score >= 6) return "Excellent password! Very strong.";
        if (score >= 4) return "Good password, but could be improved.";
        if (score >= 3) return "Medium strength, try adding symbols or numbers.";
        return "Weak password! Definitely change it.";
    }

    // When printed, just show the password itself
    @Override
    public String toString() {
        return password;
    }
}
