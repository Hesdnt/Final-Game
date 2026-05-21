public class Slime extends Musuh implements Loot {

    public Slime() {
        super("Rusdi Beracun Ngawi", 100);
    }

    @Override
    public void serangPemain() {
        System.out.println(this.namaMusuh +" Melompat dan menyerang dengan lendir lengket! Player -15 HP");
    }

    @Override
    public void suara(){
        System.out.println("Crot" );
    }

    @Override
    public void jatuhkanItem() {
        System.out.println(this.namaMusuh + " Menjatuhkan Item: Lendir Beracun");
    }
}