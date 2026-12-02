package starter.util;
import io.cucumber.datatable.DataTable;
import java.util.List;
import starter.models.LoginModel;
import starter.models.TransactionModel;

public class GetInfoFromTable {

    public static LoginModel getLoginCredentials(DataTable userLogin){
        
        List<List<String>> rows =userLogin.asLists(String.class);
        String userName="";
        String pass="";
        for(List<String> columns:rows) {
            userName = columns.get(0);
            pass = columns.get(1);
        }

        LoginModel loginModel = new LoginModel();
        loginModel.setUserName(userName);
        loginModel.setPassword(pass);

        return loginModel;
    }

    public static TransactionModel getTransactionData(DataTable transactionInfo){
        
        List<List<String>> rows =transactionInfo.asLists(String.class);
        String transactionFecha="";
        String transactionMonto="";
        String transactionDescripcion="";
        for(List<String> columns:rows) {
            transactionFecha = columns.get(0);
            transactionMonto= columns.get(1);
            transactionDescripcion = columns.get(2);
        }

        TransactionModel transactionModel = new TransactionModel();
        transactionModel.setTransactionMonto(transactionMonto);
        transactionModel.setTransactionFecha(transactionFecha);
        transactionModel.setTransactionDescripcion(transactionDescripcion);
        return transactionModel;
    }
}
