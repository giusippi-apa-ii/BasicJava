public class Table {
    private String[][] table;
    private String generatedAscii;
    private int row;
    private int column;

    private static final int ASCII_STRING_LENGTH = 3;
    private static final int ASCII_MIN = 33;
    private static final int ASCII_RANGE = 94;
    private static final int MAX_DIMENSION = 100;

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public String[][] getTable() {
        return table;
    }

    public int getMaxDimension() {
        return MAX_DIMENSION;
    }

    public void setTableDimension(int row, int column) {
        this.row = row;
        this.column = column;
        this.table = new String[row][column];
    }

    public void generateTable() {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {           
                table[i][j] = generateRandomAscii();
            }
        }
    }

    public String generateRandomAscii() {
        generatedAscii = "";
        for (int k = 0; k < ASCII_STRING_LENGTH; k++) {
            int randomAscii = (int) (Math.random() * ASCII_RANGE) + ASCII_MIN;
            char randomChar = (char) randomAscii;
            generatedAscii += randomChar; 
        }
        return generatedAscii;
    }

    public void printTable() {
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                System.out.print("{ " + table[i][j] + " }");
            }
            System.out.println("");
        }
    }

    public void updateCell(int row, int column, String newValue) {
        if (row >= 0 && row < this.row && column >= 0 && column < this.column) {
            table[row][column] = newValue;
        }
    }

    public String getCellValue(int row, int column) {
        if (row >= 0 && row < this.row && column >= 0 && column < this.column) {
            return table[row][column];
        }
        return null;
    }
}