package steps;

import static org.junit.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {

    WebDriver driver;

    @Given("que o usuário acessa a página de login")
    public void acessarPaginaLogin() throws InterruptedException {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://school.moodledemo.net/login/index.php?loginredirect=1");

        // espera para página carregar antes de digitar
        Thread.sleep(3000);
    }

    @When("ele informa o usuario {string} e senha {string}")
    public void informarUsuarioSenha(String usuario, String senha) throws InterruptedException {

        // pequena pausa antes de digitar para garantir foco no campo
        Thread.sleep(1000);
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys(usuario);

        Thread.sleep(1000);
        driver.findElement(By.id("password")).clear();
        driver.findElement(By.id("password")).sendKeys(senha);
    }

    @And("clica no botão de login")
    public void clicarBotaoLogin() throws InterruptedException {

        // pequena pausa antes de clicar
        Thread.sleep(1000);
        driver.findElement(By.id("loginbtn")).click();
    }

    @Then("o sistema deve exibir {string}")
    public void validarResultado(String resultado) {

        // não precisa de sleep depois do resultado
        if (resultado.equals("login realizado")) {
            assertTrue(driver.getPageSource().contains("My courses"));
        } else if (resultado.equals("usuario invalido") || resultado.equals("senha invalida")) {
            assertTrue(driver.getPageSource().contains("Nome de usuário ou senha errados"));
        }
    }

    @After
    public void fecharNavegador() {
        driver.quit();
    }
}