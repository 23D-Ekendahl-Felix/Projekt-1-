public class Bestallning {
    private Byggnad byggnad;
    private int manader;

    // Konstruktor
    public Bestallning(Byggnad byggnad, int manader) {
        this.byggnad = byggnad;
        this.manader = manader;
    }

    // Metod för att visa beställningsdetaljer
    public void visaBestallning() {
        byggnad.beskrivning();
        System.out.println("Betalningstid: " + manader + " månader");
    }
}
