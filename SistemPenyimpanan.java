import java.io.*;
import java.util.ArrayList;

public class SistemPenyimpanan {

    private static final String NAMA_FILE = "savegame_rpg.dat";
    private static void simpanGame(ArrayList<Musuh> dataMonster) {

        try {
            FileOutputStream fileOut = new FileOutputStream(NAMA_FILE);
            ObjectOutputStream objectout = new ObjectOutputStream(fileOut);

            objectout.writeObject(dataMonster);
            objectout.close();
            fileOut.close();

            System.out.println("Game Berhasil Disimpan !");
        } catch (Exception e) {
            System.out.println("[ERROR] Gagal Menyimpan Game: " + e.getMessage());

        }
    }

    public static ArrayList<Musuh> loadGame() {
        ArrayList<Musuh> dataTermuat = new ArrayList<>();
        try {
            FileInputStream fileIn = new FileInputStream(NAMA_FILE);
            ObjectInputStream objectIn = new ObjectInputStream(fileIn);

            dataTermuat = (ArrayList<Musuh>) objectIn.readObject();

            objectIn.close();
            fileIn.close();

            System.out.println("[SISTEM] Progress Permainan Berhasil Dimuat !");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("[SISTEM] Tidak Ada Save Data, Memulai Game Baru");
        }

        return dataTermuat;
    }
}