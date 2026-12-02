package starter.models;

public class TransactionModel {
    private String transactionFecha;
    private String transactionMonto;
    private String transactionDescripcion;

    public String getTransactionFecha() {
        return transactionFecha;
    }

    public void setTransactionFecha(String transactionFecha) {
        this.transactionFecha = transactionFecha;
    }

    public String getTransactionMonto() {
        return transactionMonto;
    }

    public void setTransactionMonto(String transactionMonto) {
        this.transactionMonto = transactionMonto;
    }

    public String getTransactionDescripcion() {
        return transactionDescripcion;
    }

    public void setTransactionDescripcion(String transactionDescripcion) {
        this.transactionDescripcion = transactionDescripcion;
    }
}
