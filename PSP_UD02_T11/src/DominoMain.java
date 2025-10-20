public class DominoMain {
    public static void main(String[] args) {

        DominoTile firstTile = new DominoTile(1, 5);
        firstTile.start();

        try {
            firstTile.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("All tiles have finished");
    }
}
