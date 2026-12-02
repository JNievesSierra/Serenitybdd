package starter.ui.login;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {
    public static Target INPUT_USER_NAME= Target.the("username input").located(By.id("username"));
    public static Target INPUT_PASSWORD= Target.the("password input").located(By.id("password"));
    public static Target BUTTON_INICIAR_SESION =Target.the("Iniciar Sesión button").locatedBy("//button[contains(., 'Iniciar sesión')]");

}
