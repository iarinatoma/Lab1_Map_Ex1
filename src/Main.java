import java.util.Arrays;

void main() {
    int[] noten = {29, 37, 38, 41, 84, 67};

    Aufgabe1 aufgabe1 = new Aufgabe1();

    System.out.println(Arrays.toString(aufgabe1.nichtAusreichendeNoten(noten)));
    System.out.println(aufgabe1.durchschnittwert(noten));
    System.out.println(Arrays.toString(aufgabe1.abgerundeteNoten(noten)));
    System.out.println(aufgabe1.maximaleAbgerundeteNote(noten));



}
