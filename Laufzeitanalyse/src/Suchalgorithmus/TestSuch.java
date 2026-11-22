
package Suchalgorithmus;

import java.util.*;

import Analyse.Stoppuhr;

public class TestSuch {

    public static void main(String[] args) {

        Scanner sn = new Scanner(System.in);

        for (int n = 15000000; n <= 20000000; n += 1000000) {

            long[] liste = SortedListGenerator.getSortedList(n);

            System.out.println("\nListenlänge: " + n);

            System.out.println("Welche Zahl wollen Sie suchen?");
            long gesucht = sn.nextLong();

            for (int i = 1; i <= 5; i++) {

                Stoppuhr stop = new Stoppuhr();

                stop.start();

                BinaereSuche.binSuch(liste, gesucht);

                stop.stopp();

                System.out.println("\nDurchlauf " + i);
                System.out.println("Laufzeit: "
                    + stop.getMillis() + " ms");
                System.out.println("Laufzeit: "
                    + stop.getSeconds() + " s");

                System.out.println("Anzahl der Vergleiche: "
                    + BinaereSuche.getVergleiche());
            }
        }

        sn.close();
    }
}
