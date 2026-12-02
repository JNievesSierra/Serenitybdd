package starter.tasks.addtransaction;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.*;
import org.openqa.selenium.By;
import starter.ui.login.AddTransactionPage;

public class AddTransaction {

    public static Performable withInfo(String transactionFecha, String transactionMonto, String transactionDescripcion){

        return Task.where("{0} adds a new transaction",
        Click.on(AddTransactionPage.BUTTON_ADD_TRANSACTION),
        Enter.theValue(transactionFecha).into(AddTransactionPage.INPUT_FECHA),
        Enter.theValue(transactionMonto).into(AddTransactionPage.INPUT_MONTO),
        Enter.theValue(transactionDescripcion).into(AddTransactionPage.INPUT_DESCRIPCION),
        Click.on(AddTransactionPage.BUTTON_GUARDAR)
        );
    }

}
