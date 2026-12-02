package starter.stepdefinitions;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.*;
import net.serenitybdd.screenplay.ensure.Ensure;
import org.openqa.selenium.By;
import starter.models.LoginModel;
import starter.models.TransactionModel;
import starter.tasks.addtransaction.AddTransaction;
import starter.tasks.addtransaction.CheckNewTransactionWasAdded;
import starter.tasks.login.Login;
import starter.tasks.navigation.NavigateTo;

import java.util.List;
import starter.util.GetInfoFromTable;

public class AddTransactionStepDefinitions {

    @Given("{actor} is logged into the application") 
    
    public void isLoggedIntoTheApplication(Actor actor, DataTable userLogin){

        LoginModel loginModel = GetInfoFromTable.getLoginCredentials((userLogin));

        actor.attemptsTo(
            NavigateTo.loginPage(),
            new Login(loginModel.getUserName(), loginModel.getPassword())
        );

    }

    @When("{actor} enters the required information for the new transaction")

    public void entersTheRequiredInformationForTheNewTransaction(Actor actor, DataTable transactionInfo){

        TransactionModel transactionModel = GetInfoFromTable.getTransactionData(transactionInfo);

        actor.attemptsTo(
            AddTransaction.withInfo(transactionModel.getTransactionFecha(), transactionModel.getTransactionMonto(), transactionModel.getTransactionDescripcion())
        );
        

    }

    @Then("{actor} should see a new transaction in the transaction list with correct details")

    public void shouldSeeANewTransactionInTheTransactionListWithCorrectDetails(Actor actor){

        actor.attemptsTo(
            new CheckNewTransactionWasAdded()
        );
        

    }


}
