import java.util.Scanner;
import java.io.File;

public class Main{
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);

		boolean running = true;
		while(running){

			System.out.println("Press 1 to start a new game and press 2 to exit.");
			String action = sc.nextLine();

			if (action.equals("1")) {
				Expedition game = new Expedition();
				System.out.println("Row number?");
				int rowNum = sc.nextInt();
				System.out.println("Column number?");
				int columnNum = sc.nextInt();
				sc.nextLine(); // pause

				if (game.startNewGame(rowNum, columnNum)) {
					System.out.println("The game is about to start...");
					while(game.getStatus().equals("ACTIVE")){
						System.out.println(game.renderMap());
						System.out.println("Energy: " +game.getEnergy() + "/" + game.getMaxEnergy() +" Relics: " +game.getCollectedRelics() +"/" +game.getRequiredRelics()+" Moves: "+ game.getMoves());
						System.out.println("Enter a command: U, D, L, R, status, map, help, quit");
						String result = game.execute(sc.nextLine());
						if (!result.equals("MOVED")){
							System.out.println(result);
						}

					}
					System.out.println(game.renderMap());
					System.out.println("Status: "+ game.getStatus());
					System.out.println("Score: "+ game.getScore());
					String name = "";
					while(!ResultStore.isValidName(name)){
						System.out.println("Enter your name:");
						name = sc.nextLine();
					}
					new File("data").mkdirs();
					ResultStore.appendResult("data/results.txt", name, game.getScore(), game.getStatus());
					String[][] records = ResultScore.loadRecords("data/results.txt");
					int bestScore = ResultScore.highestWinningScore(records);
					if (bestScore == -1) {
						System.out.println("No best score available.");
					} else{
						System.out.println("Best score: "+bestScore);
					}
				} else{
					System.out.println("Row and column numbers must be between 5-12 (included).");
				}
	
			}
			else if (action.equals("2")) {
				running = false;
			}
			else {
				System.out.println("Unknown action, please enter '1' or '2'.");
			}
		}
	}
}
