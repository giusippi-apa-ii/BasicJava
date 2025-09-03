import java.util.Scanner;

public class BasicJava {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Table table = new Table();
        TableServices tableServices = new TableServices(table, scanner);

        tableServices.startTableGeneration();
        boolean exit = false;

        while (!exit) {
            System.out.println("\nMENU:");
            System.out.println("[ 1 ] - Search");
            System.out.println("[ 2 ] - Edit");
            System.out.println("[ 3 ] - Print");
            System.out.println("[ 4 ] - Reset");
            System.out.println("[ x ] - Exit");
            System.out.print("Choose an action: ");

            String action = scanner.nextLine();

            switch (action) {
                case "1" -> tableServices.searchValue();
                case "2" -> tableServices.editValue();
                case "3" -> table.printTable();
                case "4" -> tableServices.resetTable();
                case "x" -> exit = true;
                default -> System.out.println("Invalid action");
            }
        }
        
        scanner.close();
    }
}