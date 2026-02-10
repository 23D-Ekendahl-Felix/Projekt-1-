public class Hus extends Byggnad {
    private int vaningar;
    private int yta;
    private int tomtYta;
    private boolean harKok;
    private boolean harBadrum;

    public Hus(int pris, int vaningar, int yta, int tomtYta, boolean harKok, boolean harBadrum) {
        super(pris, 0);
        this.vaningar = vaningar;
        this.yta = yta;
        this.tomtYta = tomtYta;
        this.harKok = harKok;
        this.harBadrum = harBadrum;
    }

    public void beskrivning() {
        System.out.println("Hus med " + vaningar + " våningar, yta " + yta + " kvm, tomt " + tomtYta + " kvm, pris " + pris + " kr");
    }
}
