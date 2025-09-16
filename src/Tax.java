public class Tax {
    private double tax;

    public Tax(double tax) {
        this.tax = tax;
    }

    public Tax() {
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    @Override
    public String toString() {
        return "Tax:" +
                "tax=" + tax;
    }
}