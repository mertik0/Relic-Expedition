import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.io.File;



public class ResultStore{

	public static String[][] loadRecords(String path){
		String[][] empty = new String[0][3];

		if (path == null || path.equals("")) {
			return empty;
		}
		String[][] records = new String[50][3];
		int counter = 0;

		try (Scanner scanner = new Scanner(new File(path), "UTF-8")){
			while(scanner.hasNextLine() && counter <50){
				String nextLine = scanner.nextLine();
				String[] parts = nextLine.split("\\|");
				if (parts.length == 3 && isValidName(parts[0]) && isValidOutcome(parts[2]) && isValidScore(parts[1])){
					records[counter] = parts;
					counter++;
				}
			}
		} catch (IOException e){
			return empty;
		}
		String[][] resultsList = new String[counter][3];
		for (int i =0;i<counter ;i++ ) {
			resultsList[i] = records[i];
		}
		return resultsList;
	}

	public static int highestWinningScore(String[][] records){
		int best =-1;
		for (int i=0;i<records.length ;i++ ) {
			if (records[i][2].equals("VICTORY")) {
				int score = Integer.parseInt(records[i][1]);
				if (score > best) {
					best = score;
				}
			}
		}
		return best;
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

	public static boolean isValidName(String name){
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

	private static boolean isValidScore(String score){
		if (score.length() == 0) {
			return false;
		}
		if (score.length() >10) {
			return false;
		}
		for (int i =0;i<score.length() ;i++ ) {
			char number = score.charAt(i);
			if (!(number >= '0' && number <= '9')) {
				return false;				
			}
		}
		return true;
	}
}
