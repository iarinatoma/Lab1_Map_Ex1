public class Aufgabe1 {

    public boolean ausreichendeNote(int note) {
        return note>40;
    }

    public int rundung(int note) {
        if ( note < 38 )
            return note;
        int nachstenVielfach  = (note/5 + 1) * 5;
        if (nachstenVielfach - note < 3)
            return nachstenVielfach;
        return note;
    }

    // 1)
    public int[] nichtAusreichendeNoten(int[] noten) {
        int index=0;
        for (int note : noten)
            if (!ausreichendeNote(note))
                index++;
        int[] ergebnis = new int[index];
        index = 0;
        for (int note: noten)
            if (!ausreichendeNote(note)){
                ergebnis[index] = note;
                index++;
            }
        return ergebnis; // returneaza notele care sunt nu sunt suficiente
    }

    // 2)
    public double durchschnittwert(int[] noten) {
        if (noten.length == 0)
            return 0;
        int summe = 0;
        for (int note : noten) {
            summe += note;
        }
        double avg = (double) summe / noten.length;
        return Math.round(avg * 100.0) / 100.0;
    }

    // 3)
    public int[] abgerundeteNoten(int[] noten) {
        int[] ergebnis = new int[noten.length];
        for (int i = 0; i < noten.length; i++)
                ergebnis[i] =  rundung(noten[i]);
        return ergebnis; // returneaza notele rotunjite
    }

    // 4)
    public int maximaleAbgerundeteNote(int[] noten) {
        int[] rundNoten = abgerundeteNoten(noten);
        int max = Integer.MIN_VALUE;
        for (int note : rundNoten) {
            if (note > max) {
                max = note;
            }
        }
        return max;
    }
}

