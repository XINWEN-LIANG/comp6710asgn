package comp1110.ass2;

public class Game {
    private FacadeSheet facadeSheet; //A shared FacadeSheet
    private Player player;


    /**
     * Constructor for a Game
     */
    public Game() {
        this.facadeSheet = new FacadeSheet(); //A shared FacadeSheet
        this.player = new Player(1, new PlayerSheet()); // 创建一个玩家实例
        this.player = new Player(2, new PlayerSheet());
    }

    //Just for check in main method
    public void checkFacadeUsability(Facade facade) {
        boolean canUse = player.chooseFacade(facade);
        System.out.println("Can use facade " + facade.name + ": " + player.chooseFacade(facade));
    }

    public static void main(String[] args) {
        Game game = new Game();

        //Just check by printing
        game.checkFacadeUsability(Facade.B2);
        game.checkFacadeUsability(Facade.R4b);
        game.checkFacadeUsability(Facade.Y3);
    }
}
