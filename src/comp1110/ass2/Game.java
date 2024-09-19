package comp1110.ass2;

public class Game {
    private FacadeSheet facadeSheet; // 全局共享的 FacadeSheet
    private Player player; // 一个玩家实例

    // 构造器
    public Game() {
        this.facadeSheet = new FacadeSheet(); // 初始化共享的 FacadeSheet
        this.player = new Player(1, new PlayerSheet()); // 创建一个玩家实例
    }

    // 检测某个 Facade 是否可以被使用
    public void checkFacadeUsability(Facade facade) {
        boolean canUse = player.chooseFacade(facade); // 调用 chooseFacade 方法
        System.out.println("Can use facade " + facade.name + ": " + canUse); // 打印结果
    }

    public static void main(String[] args) {
        Game game = new Game(); // 创建游戏实例

        // 检测某个 Facade 是否可以使用
        game.checkFacadeUsability(Facade.B5); // 传入一个具体的 Facade，例如 R3
        game.checkFacadeUsability(Facade.R4b); // 传入另一个 Facade
        int[][] i = new int[][]{{0, 1, 1}, {1, 1, 1}};
        System.out.println(i[0].length);
        PlayerSheet p = new PlayerSheet();
        System.out.println(p.building[0].length);
    }
}
