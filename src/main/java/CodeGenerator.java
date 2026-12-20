import java.security.SecureRandom;

public class CodeGenerator {
    private static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int CODE_LENGTH = 7;
    private final SecureRandom random = new SecureRandom();

    public String generateCode() {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < ALPHABET.length(); i++) {
            int index = random.nextInt(ALPHABET.length());
            stringBuilder.append(ALPHABET.charAt(index));
        }
        return stringBuilder.toString();
    }

}
