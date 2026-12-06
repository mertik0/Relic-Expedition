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


}
