
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        int choice;
        Scanner sc = new Scanner(System.in);
        TableService tableservice = new TableService(5);
        

        boolean running = true;

        while(running){
            System.out.println("\n===== RESTAURANT MENU =====");
            System.out.println("1. Assign Table");
            System.out.println("2. Free Table");
            System.out.println("3. Display Tables");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    try {
                        Table table =tableservice.assignTable();
                        System.out.println("assigned table is" + table.GettableNumber());
                        
                    } catch (RuntimeException e) {
                        System.out.println("something is wrong");
                    }
                    
                    break;

                case 2:
                    System.out.println("enter table number to free");
                    int tableno = sc.nextInt();
                    try {
                        tableservice.freeTable(tableno);
                        System.out.println("table is free now");
                        
                    } catch (RuntimeException e) {
                        System.out.println("there is some error");
                
                    }
                    break;

                case 3:
                    tableservice.displayTables();
                    break;

                case 4:
                    running = false;
                    System.out.println("restaurant is closed");
            
                default:
                    break;
            }
        }
    }
}
