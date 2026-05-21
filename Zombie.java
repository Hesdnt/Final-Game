public class Zombie extends Musuh implements Loot {

    public Zombie() {
        super("Sami Si-Pesulap Merah", 150);
    }

    @Override
    public void serangPemain() {
        System.out.println(this.namaMusuh + "Melompat Dan Mengkoyak Player! Player -20 HP");
    }

    
    @Override
    public void suara(){
        System.out.println("Tahan Mor" );
    }

    @Override
    public void jatuhkanItem() {
        System.out.println(this.namaMusuh + " Menjatuhkan Item: Tulang Rusak");
    }
}