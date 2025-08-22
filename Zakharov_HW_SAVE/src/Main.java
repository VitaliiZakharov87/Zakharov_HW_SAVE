import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class Main {
    public static void main(String[] args) {
        GameProgress game1 = new GameProgress(50, 2, 3, 244.14);
        GameProgress game2 = new GameProgress(60, 6, 4, 487.67);
        GameProgress game3 = new GameProgress(40, 1, 2, 112.18);

        List<GameProgress> gameList = new ArrayList<>();
        gameList.add(game1);
        gameList.add(game2);
        gameList.add(game3);

        List<String> gameNames = List.of("D://Games/savegames/game1.dat", "D://Games/savegames/game2.dat", "D://Games/savegames/game3.dat");
        int i = 0;
        for (GameProgress game : gameList) {
            try (FileOutputStream fos = new FileOutputStream(gameNames.get(i));
                 ObjectOutputStream oos = new ObjectOutputStream(fos)) {
                oos.writeObject(game);
                i++;
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }

        List<String> gameZipNames = List.of("game1_packed.dat", "game2_packed.dat", "game3_packed.dat");

        try (ZipOutputStream zout = new ZipOutputStream(new
                FileOutputStream("D://Games/savegames/zip_games.zip"))) {
            int j = 0;
            for (String gameName : gameNames) {
                try (FileInputStream fis = new FileInputStream(gameName)) {
                    ZipEntry entry = new ZipEntry(gameZipNames.get(j));
                    zout.putNextEntry(entry);
                    byte[] buffer = new byte[fis.available()];
                    fis.read(buffer);
                    zout.write(buffer);
                    zout.closeEntry();
                    j++;
                }
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

        for (String game : gameNames) {
            File myFile = new File(game);
            myFile.delete();
        }
    }
}