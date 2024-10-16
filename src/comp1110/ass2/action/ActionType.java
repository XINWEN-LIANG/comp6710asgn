package comp1110.ass2.action;

public interface ActionType {
    public String nameSpace();

    public String id();

    public static String fullId(ActionType action){
        return action.nameSpace() + ":" + action.id();
    }
}
