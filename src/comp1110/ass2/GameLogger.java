package comp1110.ass2;

import java.util.function.Consumer;

public class GameLogger {
    public enum Mode {
        TERMINAL,
        GUI
    }

    private static GameLogger INSTANCE = createInstance();

    private static GameLogger createInstance() {
        return new GameLogger();
    }

    public static GameLogger getLogger(){
        return INSTANCE;
    }

    Mode loggerMode = Mode.TERMINAL;
    Consumer<String> guiConsumer = null;

    public void setLoggerMode(Mode loggerMode) {
        this.loggerMode = loggerMode;
    }

    public void setGuiConsumer(Consumer<String> guiConsumer) {
        this.guiConsumer = guiConsumer;
    }

    public Mode getLoggerMode() {
        return loggerMode;
    }

    public Consumer<String> getGuiConsumer() {
        return guiConsumer;
    }

    public void error(String msg) {
        if (this.loggerMode == Mode.GUI && this.guiConsumer != null) {
            this.guiConsumer.accept(msg);
        } else {
            System.err.println("ERROR: " + msg);
        }
    }

    public void log(String msg){
        if (this.loggerMode == Mode.GUI && this.guiConsumer != null) {
            this.guiConsumer.accept(msg);
        } else {
            System.out.println("INFO: " + msg);
        }
    }
}
