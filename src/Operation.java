public class Operation {

    private OperationType operation;
    private double unitCost;
    private int quantity;

    public Operation(OperationType operation, double unitCost, int quantity) {
        this.operation = operation;
        this.unitCost = unitCost;
        this.quantity = quantity;
    }
    public Operation() {
    }

    public OperationType getOperation() {
        return operation;
    }

    public void setOperation(OperationType operation) {
        this.operation = operation;
    }

    public double getUnitCost() {
        return unitCost;
    }

    public void setUnitCost(double unitCost) {
        this.unitCost = unitCost;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "Operation:" +
                "operation=" + operation +
                ", unitCost=" + unitCost +
                ", quantity=" + quantity;
    }


}

