package tests;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        RegisterUser.class,
        LoginUserWithCorrectCredentials.class,
        LoginUserWithInCorrectCredentials.class,
        RegisterUserWithExistingEmail.class,
        LogoutUser.class,
        ContactUsForm.class,
        VerifyTestCasesPage.class,
        VerifyProductsPage.class,
        SearchProduct.class,
        VerifySubscriptionInHomePage.class
})

public class RegressionSuite {

}
