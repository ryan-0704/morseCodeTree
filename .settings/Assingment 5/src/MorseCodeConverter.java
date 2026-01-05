import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MorseCodeConverter {
	public static MorseCodeTree morse=new MorseCodeTree();
	
	public static String convertToEnglish(String code) {
		morse.buildTree();
		
		String[]words = code.trim().split("/");
		StringBuilder convert = new StringBuilder();
		
		for(int i=0; i<words.length; i++) {
			String[] letters = words[i].split(" ");
			for(int j=0; j<letters.length; j++) {
				convert.append(morse.fetchLetter(morse.getRoot(), letters[j]));
			}
			convert.append(" ");
		}
		return convert.toString().trim();
	}
	public static String convertToEnglish(File codeFile) throws FileNotFoundException{
		Scanner scan = new Scanner(codeFile);
		String code = scan.nextLine();
		scan.close();
		return convertToEnglish(code);
		
	}
	

}
