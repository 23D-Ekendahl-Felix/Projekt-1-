public class Lagenhet extends Byggnad {
    private int antalRum;

    public Lagenhet(int pris, int antalRum, int forradsYta) {
        super(pris, forradsYta);
        this.antalRum = antalRum;
    }

    public void beskrivning() {
        System.out.println("Lägenhet med " + antalRum + " rum, förråd " + forradsYta + " kvm, pris " + pris + " kr");
    }
}
