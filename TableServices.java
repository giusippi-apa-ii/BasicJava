import java.util.Scanner;
import java.util.regex.Pattern;

public class TableServices {
    private Table table;
    private Scanner scanner;

    public TableServices(Table table, Scanner scanner) {
        this.table = table;
        this.scanner = scanner;
    }

    public boolean validateDimensions(String dimensions) {
        if (Pattern.matches("\\d+x\\d+", dimensions)) {
            String[] parts = dimensions.split("x");

            try {
                int inputRow = Integer.parseInt(parts[0]);
                int inputColumn = Integer.parseInt(parts[1]);

                return inputRow > 0 && inputColumn > 0 && 
                       inputRow <= table.getMaxDimension() && 
                       inputColumn <= table.getMaxDimension();
            } catch (NumberFormatException e) {
                return false;
            }
        }
        return false;
    }

    public boolean validateTableIndex(String tableIndex) {
        if (Pattern.matches("\\d+,\\d+", tableIndex)) {
            String[] parts = tableIndex.split(",");
            try {
                Integer.parseInt(parts[0]);
                Integer.parseInt(parts[1]);
                return true;
            } catch (NumberFormatException e) {
                return false;
            }
        } else {
            return false;
        }
    }

    public void startTableGeneration() {
        while (true) {
            System.out.print("Input table dimensions (ROWxCOLUMN): ");
            String dimensions = scanner.nextLine();

            if (validateDimensions(dimensions)) {
                String[] dim = dimensions.split("x");
                int row = Integer.parseInt(dim[0]);
                int column = Integer.parseInt(dim[1]);
                
                table.setTableDimension(row, column);
                table.generateTable();
                table.printTable();
                break;
            } else {
                System.out.println("Enter proper format (ROWxCOLUMN)");
            }
        }
    }

    public void searchValue() {
        System.out.print("Enter value to search: ");
        String valueSearched = scanner.nextLine();

        if (valueSearched.isEmpty()) {
            System.out.println("Search value can't be empty");
            return;
        }

        boolean found = false;

        for (int i = 0; i < table.getRow(); i++) {
            for (int j = 0; j < table.getColumn(); j++) {
                String cellValue = table.getCellValue(i, j);
                int occurrences = 0;
                int index = 0;

                while ((index = cellValue.indexOf(valueSearched, index)) != -1) {
                    occurrences++;
                    index++;
                }

                if (occurrences > 0) {
                    found = true;
                    System.out.println(occurrences + " Occurence/s at " + "( " + i + "," + j + " )");
                }
            }
        }
        
        if (!found) {
            System.out.println("No occurence/s found in the table");
        }
    }

    public void editValue() {
        System.out.print("Input table index (ROW,COLUMN): ");
        String tableIndex = scanner.nextLine();

        if (validateTableIndex(tableIndex)) {
            String[] index = tableIndex.split(",");
            int rowToEdit = Integer.parseInt(index[0]);
            int columnToEdit = Integer.parseInt(index[1]);

            if (rowToEdit < table.getRow()) {
                if (columnToEdit < table.getColumn()) {
                    String currentValue = table.getCellValue(rowToEdit, columnToEdit);
                    System.out.print("Enter new value for { " + currentValue + " }: ");
                    String newValue = scanner.nextLine();
                    table.updateCell(rowToEdit, columnToEdit, newValue);
                } else {
                    System.out.println("Enter proper column index");
                }
            } else {
                System.out.println("Enter proper row index");
            }
        } else {
            System.out.println("Enter proper format (ROW,COLUMN) or number too large");
        }
    }

    public void resetTable() {
        System.out.print("Input table dimensions (ROWxCOLUMN): ");
        String dimensions = scanner.nextLine();

        if (validateDimensions(dimensions)) {
            String[] dim = dimensions.split("x");
            int row = Integer.parseInt(dim[0]);
            int column = Integer.parseInt(dim[1]);
            
            table.setTableDimension(row, column);
            table.generateTable();
            table.printTable();
        } else {
            System.out.println("Enter proper format (ROWxCOLUMN)");
        }
    }
}