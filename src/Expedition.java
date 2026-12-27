import java.util.Random;
import java.util.Locale;

public class Expedition{
	
	private char[][] map = new char[0][0];
	private int row = -1;
	private int column = -1;
	private int energy =0;
	private int maxEnergy = 0;
	private int requiredRelics = 0;
	private int collectedRelics = 0;
	private int moves = 0;
	private String status = "NOT_STARTED";
	
	public Expedition(){

	}

	public int getRow(){
		return row;
	}

	public int getColumn(){
		return column;
	}

	public int getEnergy(){
		return energy;
	}

	public int getMaxEnergy(){
		return maxEnergy;
	}

	public int getRequiredRelics(){
		return requiredRelics;
	}

	public int getCollectedRelics(){
		return collectedRelics;
	}

	public int getMoves(){
		return moves;
	}

	public String getStatus(){
		return status;
	}

	public int getScore(){
		return (100 * collectedRelics + 5 * energy);
	}

	public boolean startNewGame(int rows, int cols){
		if (rows < 5 || rows > 12 || cols <5 || cols > 12) return false;

		map = new char[rows][cols];
		for (int i = 0;i<rows ;i++ ) {
			for (int j = 0;j<cols ;j++ ) {
				map[i][j] = '.';
			}
		}

		map[0][0] = 'S';
		row = 0;
		column = 0;
		maxEnergy = 4*rows*cols;
		energy = maxEnergy;
		requiredRelics = 3;
		collectedRelics = 0;
		moves = 0;
		status = "ACTIVE";

		Random randomSeedTime = new Random(System.currentTimeMillis());

		placeTile(randomSeedTime, 'X');
		placeTile(randomSeedTime, 'R');
		placeTile(randomSeedTime, 'R');
		placeTile(randomSeedTime, 'R');
		placeTile(randomSeedTime, 'H');
		placeTile(randomSeedTime, 'H');
		placeTile(randomSeedTime, 'H');
		placeTile(randomSeedTime, 'C');

		return true;
	}

	private void placeTile(Random random, char tile) {

		while(true){
			int randomRow = random.nextInt(map.length);
			int randomColumn = random.nextInt(map[0].length);

			if (map[randomRow][randomColumn] == '.') {
				map[randomRow][randomColumn] = tile;
				break;
			}
		}
	}

	public char[][] getMap(){
		char[][] getMP = new char[map.length][];
		for (int row=0;row<map.length;row++) {
			getMP[row] = new char[map[row].length];
			for (int column=0;column<map[row].length;column++) {
				getMP[row][column] = map[row][column];
			}
		}
		return getMP;
	}

	public String renderMap(){

		if (status.equals("NOT_STARTED")) {
			return "";
		}

		String output = "";

		for (int i=0;i<map.length ;i++ ) {
			if (i>0) output += "\n"; 

			for (int j=0;j<map[0].length ;j++ ) {
				if (j>0) output += " ";
				if (i == row && column == j) {
					output += '@';
				} else{
					output += map[i][j];
				}
			}
		}

		return output;
	}

	public String move(String direction){

		if (!status.equals("ACTIVE")) return "NOT_ACTIVE";
		if (direction == null) return "INVALID_COMMAND";
		if (direction.equals("R") || direction.equals("L") || direction.equals("U") || direction.equals("D")) {
			int targetRow=row;
			int targetColumn=column;
			if (direction.equals("R")) targetColumn++;
			if (direction.equals("L")) targetColumn--;
			if (direction.equals("U")) targetRow--;
			if (direction.equals("D")) targetRow++;
			if (targetRow < 0 || targetColumn < 0 || targetRow >= map.length || targetColumn >= map[0].length) return "BLOCKED";

			row = targetRow;
			column = targetColumn;
			moves++;
			energy--;

			if (energy == 0) {
				status = "DEFEAT";
				return "DEFEAT";
			}

		} else{
			return "INVALID_COMMAND";
		}

		char spot = map[row][column];

		if (spot == 'R') {
			collectedRelics++;
			map[row][column] = '.';	
		}

		if (spot == 'H') {
			energy -= 2;
		}

		if (spot == 'C') {
			if (energy+5>=maxEnergy) {
				energy=maxEnergy;
			} else{
				energy += 5;
			}
			map[row][column] = '.';	
		}

		if (energy <= 0){
			energy = 0;
			status = "DEFEAT";
			return "DEFEAT";
		}

		if (spot == 'X') {
			if (collectedRelics == requiredRelics) {
				status = "VICTORY";
				return "VICTORY";	
			} else {
				status = "ABANDONED";
				return "ABANDONED";
			}
		}

		return "MOVED";
	}

	public String execute(String command){

		if (command == null || command.equals("")) {
			return "INVALID_COMMAND";
		}
		
		String cleanCommand = command.trim().toLowerCase(Locale.ROOT);
		if (cleanCommand.equals("status")) {
			return getStatus();
		}
		
		if (cleanCommand.equals("map")) {
			return renderMap();
		}
		
		if (cleanCommand.equals("help")) {
			return "U D L R status map help quit";
		}

		if (cleanCommand.equals("quit")) {
			if (getStatus().equals("ACTIVE")) {
				status = "ABANDONED";
				return "QUIT";
			}
			return "NOT_ACTIVE";
		}

		if (cleanCommand.equals("u")) {
			return move("U");
		}

		if (cleanCommand.equals("d")) {
			return move("D");
		}

		if (cleanCommand.equals("l")) {
			return move("L");
		}

		if (cleanCommand.equals("r")) {
			return move("R");
		}
		
		return "INVALID_COMMAND";
	}

}
