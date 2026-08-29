import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    public static String playRound(String playerMove, String computerMove) {
        if (playerMove.equalsIgnoreCase(computerMove)) {
            return "Draw";
        }
        
        if ((playerMove.equalsIgnoreCase("Rock") && computerMove.equalsIgnoreCase("Scissors")) ||
            (playerMove.equalsIgnoreCase("Paper") && computerMove.equalsIgnoreCase("Rock")) ||
            (playerMove.equalsIgnoreCase("Scissors") && computerMove.equalsIgnoreCase("Paper"))) {
            return "Player Wins";
        } else {
            return "Computer Wins";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        String[] options = {"Rock", "Paper", "Scissors"};
        int totalRounds = 5; // N = 5 rounds
        
        String[] playerMoves = new String[totalRounds];
        String[] computerMoves = new String[totalRounds];
        String[] results = new String[totalRounds];
        
        int wins = 0, losses = 0, draws = 0;

        for (int i = 0; i < totalRounds; i++) {
            System.out.println("\n--- Round " + (i + 1) + " ---");
            System.out.print("Enter your move (Rock, Paper, Scissors): ");
            String pMove = scanner.nextLine().trim();

            // Pick computer move randomly
            String cMove = options[random.nextInt(3)];
            String result = playRound(pMove, cMove);
            
            playerMoves[i] = pMove;
            computerMoves[i] = cMove;
            results[i] = result;

            if (result.equals("Player Wins")) {
                wins++;
            } else if (result.equals("Computer Wins")) {
                losses++;
            } else {
                draws++;
            }

            System.out.println("Computer chose: " + cMove);
            System.out.println("Result: " + result);
        }

        // Summary Table
        System.out.println("\n==============================================");
        System.out.println("Round | Player Move | Computer Move | Result");
        System.out.println("----------------------------------------------");
        for (int i = 0; i < totalRounds; i++) {
            System.out.printf("%-5d | %-11s | %-13s | %s\n", (i + 1), playerMoves[i], computerMoves[i], results[i]);
        }

        double winPercentage = ((double) wins / totalRounds) * 100;
        System.out.println("----------------------------------------------");
        System.out.printf("Wins: %d | Losses: %d | Draws: %d | Win %% = %.1f%%\n", wins, losses, draws, winPercentage);
        
        scanner.close();
    }
}