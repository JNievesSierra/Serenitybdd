package starter.ui.login;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class AddTransactionPage {
    
    public static Target BUTTON_ADD_TRANSACTION = Target.the("add transaction button").located(By.xpath("//button[@data-target='#transactionModal']"));
    public static Target INPUT_FECHA = Target.the("fecha input").locatedBy("//input[@type='date']");
    public static Target INPUT_MONTO = Target.the("monto input").locatedBy("//input[@id='amount']");
    public static Target INPUT_DESCRIPCION = Target.the("descripcion input").located(By.id("description"));
    public static Target BUTTON_GUARDAR = Target.the("guardar button").locatedBy("//button[contains(.,'Guardar')]");
    public static Target TRANSACTION_TABLE =   Target.the("tabla de transaccion").locatedBy("//tbody[@id='transactions-list']");

    public static String TRANSACTION_TABLE_XPATH = "//tbody[@id='transactions-list']";
}
