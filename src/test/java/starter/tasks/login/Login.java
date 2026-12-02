package starter.tasks.login;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.*;
import org.openqa.selenium.By;
import starter.ui.login.LoginPage;

public class Login implements Task {
    
    private final String userName;
    private final String pass;

    public  Login(String userName, String pass){

        this.userName=userName;
        this.pass=pass;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            Enter.theValue(this.userName).into(LoginPage.INPUT_USER_NAME),
            Enter.theValue(this.pass).into(LoginPage.INPUT_PASSWORD),
            Click.on(LoginPage.BUTTON_INICIAR_SESION)
        );

    }
}
