import java.io.FileWriter;
import java.io.IOException;



public class ResultStore{

	public static String[][] loadRecords(String path){
		String[][] empty = new String[0][3];
		return empty;
	}

	public static int highestWinningScore(String[][] records){
		return -1;
	}

	public static boolean appendResult(String path, String name, int score, String outcome){
		if (path == null) {
			return false;
		}
		if (path.trim().equals("")) {
			return false;
		}
		if (!isValidName(name)) {
			return false;
		}
		if (score < 0) {
			return false;
		}
		if (!isValidOutcome(outcome)) {
			return false;
		}

		try(FileWriter fileWriter = new FileWriter(path, true)){
			fileWriter.write(name+"|"+score+"|"+outcome+"\n");
			return true;
		} catch (IOException e){
			return false;
		}

	}

	private static boolean isValidName(String name){
		if (name == null) {
			return false;
		}
		if (name.length() < 1 || name.length() > 20) {
			return false;
		}
		for (int i =0;i<name.length() ;i++ ) {
			char letter = name.charAt(i);
			if (!((letter >= 'a' && letter <= 'z') || (letter >= 'A' && letter <= 'Z') || (letter >= '0' && letter <= '9') || letter=='_' || letter=='-' )) {
				return false;				
			}
		}
		return true;
	}

	private static boolean isValidOutcome(String outcome){
		if (outcome == null) {
			return false;
		}
		if (outcome.equals("VICTORY") || outcome.equals("DEFEAT") || outcome.equals("ABANDONED")) {
			return true;
		}
		return false;
	}
}
