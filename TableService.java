import java.util.ArrayList;
import java.util.List;


public class TableService {
    private List<Table> tables = new ArrayList<>();

    public TableService(int totalTables){
        for(int i=0; i<=totalTables; i++){
            tables.add(new Table(i));
        }
    }

    public Table FindFreeTable(){
        for(Table table : tables){
            if (table.getStatus()==TableStatus.FREE) {
                return table;
                
            }
        }
        return null;
    }

    public Table assignTable(){
        Table table = FindFreeTable();
        if (table == null) {
            throw new RuntimeException("No tables available");

            
        }
        table.occupy();
        return table;

    }

    public void freeTable(int TableNumber){
        for(Table table:tables){
            if (table.GettableNumber()==TableNumber) {
                table.free();
                return;
            }
        }
        throw new RuntimeException("please enter valid table number:");

    }
    public void displayTables(){
        System.out.println("TABLE STATUS");
        for(Table table : tables){
            System.out.println("table: " + table.GettableNumber() + "status" + table.getStatus());
        }
    }
    
}
