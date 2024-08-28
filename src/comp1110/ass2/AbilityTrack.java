package comp1110.ass2;

public enum AbilityTrack {;
    private char color;
    private boolean[] track;

    //检测星星和加号symbol是否已经解锁
    public boolean isUnlocked(){
        return false;
    }

    //检测能力条是否满了，满了就加两分
    public boolean isFull(){
        return false;
    }
}
