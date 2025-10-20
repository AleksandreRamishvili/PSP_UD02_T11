import java.util.Random;

public class DominoTile extends Thread {
    private int tileNumber;
    private int totalTiles;
    private Random random = new Random();
    private DominoTile nextTile;

    public DominoTile(int tileNumber, int totalTiles) {
        this.tileNumber = tileNumber;
        this.totalTiles = totalTiles;
        this.setName("Tile-" + tileNumber);
    }

    @Override
    public void run() {
        if (tileNumber < totalTiles) {
            nextTile = new DominoTile(tileNumber + 1, totalTiles);
            nextTile.start();
        }

        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " iteration: " + i);
            try {
                Thread.sleep(100 + random.nextInt(501));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        if (nextTile != null) {
            try {
                nextTile.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println(getName() + " finished");
    }
}