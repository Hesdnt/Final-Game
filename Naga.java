public class Naga extends Musuh implements Terbang, Loot {

    public Naga() {
        super("Shenlong JMK 48", 500);
    }

    @Override
    public void serangPemain() {
        System.out.println(this.namaMusuh + " Menghembuskan Cipratan Becek Yang Menghanyutkan! Player -50 HP");
    }

    @Override
    public void suara(){
        System.out.println("Kuuks" );
    }

    @Override
    public void lepasLandas() {
        System.out.println(this.namaMusuh + " Lepas Landas Dan Terbang Tinggi ! Player Sulit Menyerang !");
    }

    @Override
    public void seranganUdara() {
        System.out.println(this.namaMusuh + " Melakukan Serangan Udara Badai Muani ! Player -80 HP");
    }

    @Override
    public void jatuhkanItem() {
        System.out.println(this.namaMusuh + " Menjatuhkan Item: Sisik Naga Legendaris");
    }
}