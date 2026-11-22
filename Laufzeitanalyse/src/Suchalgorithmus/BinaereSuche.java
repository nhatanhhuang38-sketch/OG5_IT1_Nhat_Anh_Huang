
package Suchalgorithmus;

public class BinaereSuche {

    private static long vergleiche = 0;

    public static void binSuch(long[] liste, long gesucht) {

        vergleiche = 0;

        int links = 0;
        int rechts = liste.length - 1;

        while (links <= rechts) {

            int mitte = (links + rechts) / 2;

            vergleiche++;

            if (liste[mitte] == gesucht) {
                return;
            }

            vergleiche++;

            if (liste[mitte] < gesucht) {
                links = mitte + 1;
            } else {
                rechts = mitte - 1;
            }
        }
    }

    public static long getVergleiche() {
        return vergleiche;
    }
}
