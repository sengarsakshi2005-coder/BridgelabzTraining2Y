import java.util.Scanner;

public class pni {

    public static String getComputerChoice() {
        int choice = (int)(Math.random() * 3);

        if (choice == 0) {
            return "Rock";
        } else if (choice == 1) {
            return "Paper";
        } else {
            return "Scissors";
        }
    }

    public static String findWinner(String player, String computer) {
        if (player.equals(computer)) {
            return "Draw";
        }

        if (player.equals("Rock") && computer.equals("Scissors")) {
            return "Player";
        }

        if (player.equals("Paper") && computer.equals("Rock")) {
            return "Player";
        }

        if (player.equals("Scissors") && computer.equals("Paper")) {
            return "Player";
        }

        return "Computer";
    }

    public static String[][] calculateStats(int playerWins, int computerWins, int games) {
        double playerPercentage = (playerWins * 100.0) / games;
        double computerPercentage = (computerWins * 100.0) / games;

        return new String[][]{
            {"Player Wins", String.valueOf(playerWins)},
            {"Computer Wins", String.valueOf(computerWins)},
            {"Player Percentage", String.valueOf(playerPercentage)},
            {"Computer Percentage", String.valueOf(computerPercentage)}
        };
    }

    public static void displayResults(String[][] games, String[][] stats) {
        System.out.println("Game\tPlayer\tComputer\tWinner");

        for (int i = 0; i < games.length; i++) {
            System.out.println(
                games[i][0] + "\t" +
                games[i][1] + "\t" +
                games[i][2] + "\t\t" +
                games[i][3]
            );
        }

        System.out.println();
        System.out.println("Statistics");

        for (int i = 0; i < stats.length; i++) {
            System.out.println(stats[i][0] + " = " + stats[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numberOfGames = input.nextInt();

        if (numberOfGames <= 0) {
            System.out.println("Invalid Number of Games.");
            System.exit(0);
        }

        String[][] games = new String[numberOfGames][4];

        int playerWins = 0;
        int computerWins = 0;

        for (int i = 0; i < numberOfGames; i++) {
            String playerChoice = input.next();

            String computerChoice = getComputerChoice();
            String winner = findWinner(playerChoice, computerChoice);

            if (winner.equals("Player")) {
                playerWins++;
            } else if (winner.equals("Computer")) {
                computerWins++;
            }

            games[i][0] = String.valueOf(i + 1);
            games[i][1] = playerChoice;
            games[i][2] = computerChoice;
            games[i][3] = winner;
        }

        String[][] stats = calculateStats(
            playerWins,
            computerWins,
            numberOfGames
        );

        displayResults(games, stats);

        input.close();
    }
}