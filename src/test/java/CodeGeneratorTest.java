import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CodeGeneratorTest {
    @Test
    void shouldGenerateSevenCharacterCode() {
        CodeGenerator codeGenerator = new CodeGenerator();
        String code = codeGenerator.generateCode();
        assertEquals(7, code.length());
    }

    @Test
    void shouldContainOnlyValidCharacters() {
        String allowedCharacters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        CodeGenerator codeGenerator = new CodeGenerator();
        String code = codeGenerator.generateCode();
        // not sure how to like cannot imagine the flow or pseudocode on how to write
        // this

        for (int i = 0; i < code.length(); i++) {
            char c = code.charAt(i);
            assertTrue(
                    allowedCharacters.indexOf(c) != -1, "Invalid character found: " + c);
        }

    }

    @Test
    void shouldGenerateNonNullCode() {
        CodeGenerator codeGenerator = new CodeGenerator();
        String code = codeGenerator.generateCode();
        assertNotNull(code);
    }

}