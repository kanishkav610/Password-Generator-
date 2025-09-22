// Builds the set of characters we can use to make a password
public class PasswordPool {

    private final StringBuilder pool;

    // Different groups of characters to choose from
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMBERS   = "0123456789";
    private static final String SYMBOLS   = "!@#$%^&*()-_=+\\/~?";

    // Constructor – add selected character types to the pool
    public PasswordPool(boolean includeUpper, boolean includeLower,
                        boolean includeNumbers, boolean includeSymbols) {
        pool = new StringBuilder();
        if (includeUpper)   pool.append(UPPERCASE);
        if (includeLower)   pool.append(LOWERCASE);
        if (includeNumbers) pool.append(NUMBERS);
        if (includeSymbols) pool.append(SYMBOLS);
    }

    // Return the final character set as a String
    public String getPool() {
        return pool.toString();
    }
}

