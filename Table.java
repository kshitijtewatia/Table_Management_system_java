public class Table {
    private int TableNumber;
    private TableStatus status;

    public Table(int TableNumber){
        this.TableNumber = TableNumber;
        this.status = TableStatus.FREE;
    }

    public int GettableNumber() {
        return TableNumber;

    }
    public TableStatus getStatus(){
        return status;
    }

    public void occupy(){
        status = TableStatus.OCCUPIED;
    }
    public void free(){
        status = TableStatus.FREE;
    }
}
