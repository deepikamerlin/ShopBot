package data;

import org.testng.annotations.DataProvider;

public class LoginData {

    @DataProvider(name = "loginData")

    public Object[][] getData() {

        return new Object[][]{

                {"standard_user", "secret_sauce"},
                {"locked_out_user", "secret_sauce"},
                {"", ""}
        };
    }
}