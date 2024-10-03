package comp1110.ass2;

public class Game {
    private FacadeSheet facadeSheet; //A shared FacadeSheet
    private Player player;


    /**
     * Constructor for a Game
     */
    public Game() {
        this.facadeSheet = new FacadeSheet(); //A shared FacadeSheet
        this.player = new Player(1, new PlayerSheet());
        this.player = new Player(2, new PlayerSheet());
    }

    //Just for check in main method
    public void checkFacadeUsability(Tile tile) {
        boolean canUse = player.chooseTile(tile);
        System.out.println("Can use facade " + tile.name + ": " + player.chooseTile(tile));
    }

    public static void main(String[] args) {
        Game game = new Game();

        //Just check by printing
        game.checkFacadeUsability(Tile.B2);
        game.checkFacadeUsability(Tile.R4b);
        game.checkFacadeUsability(Tile.Y3);
    }
}
