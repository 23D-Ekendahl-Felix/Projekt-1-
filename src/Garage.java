public class Garage extends Byggnad {
    private int bilPlatser;

    public Garage(int pris, int bilPlatser, int forradsYta) {
        super(pris, forradsYta);
        this.bilPlatser = bilPlatser;
    }

    public void beskrivning() {
        System.out.println("Garage med " + bilPlatser + " bilplatser, förråd " + forradsYta + " kvm, pris " + pris + " kr");
    }
}
