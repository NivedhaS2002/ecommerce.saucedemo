package tests;

import base.BaseTest;
import pages.LoginPage;
import utilities.ExcelReader;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

@DataProvider(name="loginData")

public Object[][] getData() throws Exception{

return ExcelReader.getData();

}

@Test(dataProvider="loginData")

public void loginTest(String username,String password) throws Exception{

LoginPage login = new LoginPage(driver);

login.login(username,password);

}

}