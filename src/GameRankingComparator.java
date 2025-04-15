/**********************************************************************************************
 * @file : GameRankingComparator.java
 * @description : Compares two Game objects based on year released, global sales ranking,
 *                publisher, console format, and genre of game.
 * @author : Ella Shipman
 * @date : 26 February 2025
 *********************************************************************************************/

import java.util.*;

public class GameRankingComparator implements Comparator<Game> {
    @Override
    public int compare(Game g1, Game g2) {
        int ReleaseYearCompare = Integer.compare(g1.getYear(), g2.getYear());
        int RankingCompare = Integer.compare(g1.getRanking(), g2.getRanking());
        int PublisherCompare = (g1.getPublisher().compareToIgnoreCase(g2.getPublisher()));
        int ConsoleCompare = (g1.getConsole().compareToIgnoreCase(g2.getConsole()));
        int GenreCompare = (g1.getGenre().compareToIgnoreCase(g2.getGenre()));

        if (ReleaseYearCompare == 0) {
            if (ConsoleCompare == 0) {
                if (PublisherCompare == 0) {
                    if (GenreCompare == 0) {
                        return RankingCompare * -1;
                    }
                    return GenreCompare;
                }
                return PublisherCompare;
            }
            return ConsoleCompare;
        } else {
            return ReleaseYearCompare;
        }

    }
}

