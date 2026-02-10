import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Bestallning> bestallningar = new ArrayList<>();

        // Huvudprogram loop
        boolean programKors = true;

        System.out.println("--- Byggnadsprogrammet startar ---");
        // Meny loop
        while (programKors) {
            System.out.println("\n--- Meny ---");
            System.out.println("1. Skapa beställning");
            System.out.println("2. Se beställningar");
            System.out.println("3. Avsluta programmet");
             System.out.println("............................");
            System.out.print("Välj ett alternativ: ");
            int val = scanner.nextInt();
            
            // Hantera menyval31
            switch (val) {

                case 1:
                    System.out.println("--- Skapa byggnad ---");
                    System.out.println("1. Lägenhet");
                    System.out.println("2. Hus");
                    System.out.println("3. Garage");
                    System.out.println("............................");
                    System.out.print("Välj typ av byggnad: ");

                    int byggnadVal = scanner.nextInt();
                    // Skapa byggnad baserat på användarval
                    if (byggnadVal == 1) {
                        Lagenhet lagenhet = new Lagenhet(1500000, 3, 10);
                        Bestallning byggnad = new Bestallning(lagenhet, 12);
                        bestallningar.add(byggnad);
                        System.out.println("Lägenhet skapad.");

                    } else if (byggnadVal == 2) {
                        Hus hus = new Hus(3000000, 2, 120, 500, true, true);
                        Bestallning byggnad = new Bestallning(hus, 24);
                        bestallningar.add(byggnad);
                        System.out.println("Hus skapat.");

                    } else if (byggnadVal == 3) {
                        Garage garage = new Garage(800000, 2, 15);
                        Bestallning byggnad = new Bestallning(garage, 6);
                        bestallningar.add(byggnad);
                        System.out.println("Garage skapat.");

                    } else {
                        System.out.println("Ogiltigt val.");
                    }
                    break;

                case 2:
                    // Visa alla beställningar
                    System.out.println("--- Beställningar ---");
                    if (bestallningar.size() == 0) {
                        System.out.println("Inga beställningar finns.");
                    } else {
                        for (Bestallning byggnad : bestallningar) {
                            byggnad.visaBestallning();
                            System.out.println();
                        }
                    }
                    break;

                case 3:
                    // Avsluta programmet
                    programKors = false;
                    break;

                default:
                    // Ogiltigt val
                    System.out.println("Ogiltigt val.");
            }
        }
        // Stäng scanner och avsluta program
        scanner.close();
        System.out.println("--- Programmet avslutas ---");
    }
}
