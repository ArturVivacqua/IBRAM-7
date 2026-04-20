package tests;

import io.appium.java_client.MobileBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.*;
import org.openqa.selenium.By;

import java.net.URL;
import java.time.Duration;

public class CadastrarOsTest {

    private static AndroidDriver driver;

    // ==================================================
    // LOGIN
    // ==================================================

    private static final By campoUsuario = MobileBy.AndroidUIAutomator(
            "new UiSelector().resourceId(\"text-input-outlined\").instance(0)"
    );

    private static final By campoSenha = MobileBy.AndroidUIAutomator(
            "new UiSelector().resourceId(\"text-input-outlined\").instance(1)"
    );

    private static final By botaoEntrar = MobileBy.AccessibilityId("Entrar");

    // ==================================================
    // HOME
    // ==================================================

    private static final By botaoOrdemServico = MobileBy.AndroidUIAutomator(
            "new UiSelector().descriptionContains(\"Ordem\")"
    );

    // ==================================================
    // ORDEM DE SERVICO
    // ==================================================

    private static final By botaoSincronizar = By.xpath(
            "(//android.widget.Button[@resource-id=\"icon-button\"])[2]"
    );

    // ==================================================
    // SETUP
    // ==================================================

    @BeforeClass
    public static void iniciar() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("ZF52537HLS")
                .setUdid("ZF52537HLS")
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setAppPackage("com.level33.gaviao")
                .setAppActivity("com.level33.gaviao.MainActivity")
                .setNoReset(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));

        driver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"),
                options
        );

        reiniciarApp();
        realizarLogin();
        aguardarHome();
    }

    // ==================================================
    // TESTE PRINCIPAL
    // ==================================================

    @Test
    public void fluxoLoginEOrdemServico() {

        garantirHome();

        System.out.println("FLUXO -> Entrando em Ordem de Servico");

        esperarElemento(botaoOrdemServico, 12000);
        driver.findElement(botaoOrdemServico).click();

        System.out.println("FLUXO -> Validando tela de Ordem de Servico");

        esperarElemento(botaoSincronizar, 12000);
        sleep(2000);
    }

    // ==================================================
    // LOGIN
    // ==================================================

    private static void realizarLogin() {
        try {
            driver.findElement(campoUsuario);
        } catch (Exception e) {
            return;
        }

        driver.findElement(campoUsuario).sendKeys("0001");
        driver.findElement(campoSenha).sendKeys("123");
        driver.findElement(botaoEntrar).click();

        sleep(2500);
    }

    private static void aguardarHome() {
        esperarElemento(botaoOrdemServico, 15000);
    }

    // ==================================================
    // GARANTE HOME
    // ==================================================

    private void garantirHome() {
        int tentativas = 0;
        while (!elementoExiste(botaoOrdemServico) && tentativas < 3) {
            driver.navigate().back();
            sleep(1200);
            tentativas++;
        }
    }

    // ==================================================
    // REINICIAR APP
    // ==================================================

    private static void reiniciarApp() {
        driver.terminateApp("com.level33.gaviao");
        sleep(1200);
        driver.activateApp("com.level33.gaviao");
        sleep(3000);
    }

    // ==================================================
    // ESPERA
    // ==================================================

    private static void esperarElemento(By by, long timeoutMs) {
        long fim = System.currentTimeMillis() + timeoutMs;

        while (System.currentTimeMillis() < fim) {
            try {
                driver.findElement(by);
                return;
            } catch (Exception ignored) {
                sleep(300);
            }
        }

        Assert.fail("Elemento nao encontrado: " + by);
    }

    private boolean elementoExiste(By by) {
        try {
            driver.findElement(by);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (Exception ignored) {}
    }

    @AfterClass
    public static void finalizar() {
        if (driver != null) driver.quit();
        System.out.println("TESTE FINALIZADO COM SUCESSO");
    }
}
