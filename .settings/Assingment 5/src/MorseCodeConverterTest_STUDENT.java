import static org.junit.jupiter.api.Assertions.*; 

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class MorseCodeConverterTest_STUDENT {

    @Test
    public void testConvertToEnglish_singleWord() {
        String morse = "... --- ...";
        assertEquals("sos", MorseCodeConverter.convertToEnglish(morse));
    }

    @Test
    public void testConvertToEnglish_multipleWords() {
        String morse = "... --- ... / - .... .. ... / .. ... / .- / - . ... -";
        assertEquals("sos this is a test", MorseCodeConverter.convertToEnglish(morse));
    }

    @Test
    public void testConvertToEnglish_withExtraSpaces() {
        String morse = "   .... . .-.. .-.. ---   /   .-- --- .-. .-.. -..   ";
        assertEquals("hello world", MorseCodeConverter.convertToEnglish(morse));
    }
    
    @Test
    public void testConvertToEnglish_fileInput() throws IOException {
        File file = new File("C:\\Users\\jones\\OneDrive - montgomerycollege.edu\\Eclipse\\Assingment 5b\\src\\morse_test.txt");
        
        String result = MorseCodeConverter.convertToEnglish(file);
        assertEquals("hello world", result);

    }

    
}
