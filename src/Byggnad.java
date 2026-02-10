public class Byggnad {
    protected int pris;
    protected int forradsYta;

    public Byggnad(int pris, int forradsYta) {
        this.pris = pris;
        this.forradsYta = forradsYta;
    }

    public void beskrivning() {
        // skrivs över i barnklasser
    }
}
