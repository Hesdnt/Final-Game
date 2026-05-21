import java.util.Scanner;

public class ArenaPertarungan {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Musuh[] wave = new Musuh[4];
        wave[0] = new Slime();
        wave[1] = new Naga();
        wave[2] = new Slime();
        wave[3] = new Zombie();

        System.out.println("===========================");
        System.out.println("Wave Monster");
        System.out.println("===========================");
        System.out.println("Awas Wave Berikutnya !");

        boolean isBermain = true;

        while (isBermain) {
            System.out.println("\n--- Status Monster ---\n");

            for (int i = 0; i < wave.length; i++) {
                if (wave[i].healthPoint > 0) {
                    System.out.println((i + 1) + ". " + wave[i].namaMusuh + " (HP: " + wave[i].healthPoint + ")");
                } else {
                    System.out.println((i + 1) + ". " + wave[i].namaMusuh + " (Tewas)");
                }
            }

            System.out.println("5. Kabur Dari Pertarungan");
            System.out.print("\nPilih Target Monster Yang Ingin Diserang (1/2/3/4) Atau 5 untuk Kabur : ");

            try {

                int target = input.nextInt();

                if (target == 5) {
                    System.out.println("Anda Kabur Dari Arena Pertarungan !");
                    isBermain = false;

                } else if (target < 1 || target > 4) {
                    throw new TargetMatiException("Target Yang Anda Pilih Tidak Valid ! Harap Pilih Antara 1 - 5");

                } else {
                    System.out.print("Masukan Damage Serangan Anda (10 - 100) : ");
                    int power = input.nextInt();

                    if (wave[target - 1].healthPoint <= 0) {
                        throw new TargetMatiException("Target Yang Anda Pilih Sudah Tewas ! Harap Pilih Target Lain");
                    }

                    if (power < 10 || power > 100) {
                        throw new SeranganTidakValidException(
                                "Damage Serangan Tidak Valid ! Kekuatan Harus Diantara 10 - 100");
                    }

                    System.out.println("\n>>>> Hasil Serangan Anda <<<<");
                    int indeksMonster = target - 1;
                    wave[indeksMonster].terimaDamage(power);

                    if (wave[indeksMonster].healthPoint <= 0) {
                        System.out.println(wave[indeksMonster].namaMusuh + " Telah Kalah !");

                        if (wave[indeksMonster] instanceof Loot) {
                            Loot monsterLoot = (Loot) wave[indeksMonster];
                            monsterLoot.jatuhkanItem();
                        }
                    }
                }

                System.out.println("\n<<<< Giliran Monster Membalas >>>>\n");

                for (int i = 0; i < wave.length; i++) {

                    if (wave[i].healthPoint > 0) {
                        Musuh monsterAktif = wave[i];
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

            } catch (java.util.InputMismatchException e) {
                System.out.println("Input Tidak Valid ! Harap Masukan Angka");
                input.nextLine();

            } catch (TargetMatiException e) {
                System.out.println("Kesalahan Game ! " + e.getMessage());

            } catch (SeranganTidakValidException e) {
                System.out.println("Terjadi Kesalahan Sistem ! " + e.getMessage());
            }

            boolean semuaMati = true;
            for (int i = 0; i < wave.length; i++) {

                if (wave[i].healthPoint > 0) {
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