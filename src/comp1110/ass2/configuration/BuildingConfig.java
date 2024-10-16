package comp1110.ass2.configuration;

public class BuildingConfig {
    public int width;
    public int height;
    protected int[] coaColumn;
    protected int[] coaRow;

    public int[] getCoaColumn() {
        return coaColumn;
    }

    public int[] getCoaRow() {
        return coaRow;
    }

    public void setCoaColumn(int[] coaColumn) {
        this.coaColumn = coaColumn;
    }

    public void setCoaRow(int[] coaRow) {
        this.coaRow = coaRow;
    }
}
