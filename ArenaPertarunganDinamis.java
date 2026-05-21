import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class ArenaPertarunganDinamis {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Musuh> wave = new ArrayList<>();
        wave.add(new Slime());
        wave.add(new Naga());
        wave.add(new Zombie());
        wave.add(new Slime());

        System.out.println("===========================");
        System.out.println("Wave Monster");
        System.out.println("===========================");
        System.out.println("Awas Wave Berikutnya !");

        boolean isBermain = true;

        while (isBermain && !wave.isEmpty()) {
            System.out.println("\n--- Status Monster ---\n");

            for (int i = 0; i < wave.size(); i++) {
                
                Musuh m = wave.get(i);
                System.out.println((i + 1) + ". " + m.namaMusuh + " (HP: " + m.healthPoint + ")");
            }

            System.out.println("....................");
            System.out.println("8. [Save Game]");
            System.out.println("9. [Load Game]");

            System.out.println("0. Kabur Dari Permainan");
            System.out.print("\nPilih Target Monster (1-" + wave.size() + ") Atau Aksi Lainnya : ");
            
            try {

                int pilihTarget = input.nextInt();

                if (pilihTarget == 0) {
                    System.out.println("Anda Kabur Dari Arena Pertarungan !");
                    isBermain = false;
                    continue;
                } else if (pilihTarget == 8) {
                    try (ObjectOutputStream oos = new ObjectOutputStream( new FileOutputStream("savegame_rpg.dat"))) {

                        oos.writeObject(wave);
                        System.out.println(">>> BERHASIL : Game Telah Disimpan !");

                    } catch (Exception e) {
                        System.out.println(">>> GAGAL : Game Gagal Untuk Disimpan");
                    }

                    continue;

                } else if (pilihTarget == 9) {
                    try (ObjectInputStream ois = new ObjectInputStream( new FileInputStream("savegame_rpg.dat"))) {

                        wave = (ArrayList<Musuh>) ois.readObject();
                        System.out.println(">>> BERHASIL : Game Berhasil Dimuat !");

                    } catch (FileNotFoundException e) {
                        System.out.println(">>> GAGAL : Belum Terdapat File Save, Silahkan Save Terlebih Dahulu");

                    } catch (IOException | ClassNotFoundException e) {
                        System.out.println(">>> GAGAL : Terjadi Kesalahan Saat Memuat Game ! " + e.getMessage());
                    }

                    continue;
                    
                } else if (pilihTarget < 1 || pilihTarget > wave.size()) {
                    System.out.println("Pilihan Target Anda Meleset !");
                    
                } else {
                    System.out.print("Masukan Damage Serangan Anda (10 - 100) : ");
                    int power = input.nextInt();
                
                    int indeksMonster = pilihTarget - 1;
                    Musuh target = wave.get(indeksMonster);

                if (power < 10 || power > 100) {
                    throw new SeranganTidakValidException("Damage Serangan Tidak Valid ! Kekuatan Harus Diantara 10 - 100");
                    }

                    System.out.println("\n>>>> Hasil Serangan Anda <<<<");
            
                    target.terimaDamage(power);

                    if (target.healthPoint <= 0) {
                        System.out.println(target.namaMusuh + " Tewas !");

                        if (target instanceof Loot) {
                            Loot loot = (Loot) target;
                            loot.jatuhkanItem();
                            wave.remove(indeksMonster);
                        }
                    }
                }

            }   catch (Exception e) {
                    System.out.println("Terjadi Kesalahan input, Coba Lagi !");
                    input.nextLine();
                    continue;
                }

                if (wave.isEmpty()) {
                    System.out.println("\nSelamat ! Anda Telah Mengalahkan Semua Monster !");
                    break;
                }

                System.out.println("\n<<<< Giliran Monster Membalas >>>>\n");

                for (int i = 0; i < wave.size(); i++) {

                    if (wave.get(i).healthPoint > 0) {
                        Musuh monsterAktif = wave.get(i);
                        monsterAktif.suara();

                        if (monsterAktif instanceof Terbang) {
                            System.out.println("[PERINGATAN ! SERANGAN UDARA TERDEKTESI]");
                            Terbang monsterTerbang = (Terbang) monsterAktif;
                            monsterTerbang.lepasLandas();
                            monsterTerbang.seranganUdara();

                        } else {
                            monsterAktif.serangPemain();
                        }
                    }
                }

            boolean semuaMati = true;
            for (int i = 0; i < wave.size(); i++) {

                if (wave.get(i).healthPoint > 0) {
                    semuaMati = false;
                    break;
                }
            }

            if (semuaMati) {
                System.out.println("\nSelamat ! Anda Telah Mengalahkan Semua Monster !");
                isBermain = false;
            }
        }

        input.close();
        System.out.println("Permainan Berakhir");
    }
}