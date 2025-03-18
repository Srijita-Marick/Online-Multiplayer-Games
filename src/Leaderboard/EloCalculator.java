package Leaderboard;

public class EloCalculator {

    public static double[] statCalculator(double ratingPlayer1, double ratingPlayer2, int result) {
        final int K = 32; // K-factor

        double expectedScore1 = 1 / (1 + Math.pow(10, (ratingPlayer2 - ratingPlayer1) / 400.0));
        double expectedScore2 = 1 / (1 + Math.pow(10, (ratingPlayer1 - ratingPlayer2) / 400.0));

        double score1, score2;

        if (result == 1) { // P1 wins
            score1 = 1.0;
            score2 = 0.0;
        } else if (result == 0) { // Draw
            score1 = 0.5;
            score2 = 0.5;
        } else { // P2 wins
            score1 = 0.0;
            score2 = 1.0;
        }

        double newRatingPlayer1 = ratingPlayer1 + K * (score1 - expectedScore1);
        double newRatingPlayer2 = ratingPlayer2 + K * (score2 - expectedScore2);

        return new double[]{newRatingPlayer1, newRatingPlayer2};
    }

}