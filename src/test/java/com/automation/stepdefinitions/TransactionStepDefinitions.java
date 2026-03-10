package com.automation.stepdefinitions;

import com.automation.pages.DashboardPage;
import com.automation.pages.LoginPage;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.core.Serenity;

import static org.assertj.core.api.Assertions.assertThat;

public class TransactionStepDefinitions {

    private final LoginPage loginPage = new LoginPage();
    private final DashboardPage dashboardPage = new DashboardPage();

    private static final String TEST_EMAIL    = TestCredentials.EMAIL;
    private static final String TEST_PASSWORD = TestCredentials.PASSWORD;

    @Dado("el usuario se encuentra en la página de inicio de sesión")
    public void elUsuarioSeEncuentraEnLaPáginaDeInicioDeSesión() {
        loginPage.navigateTo();
    }

    @Cuando("el usuario ingresa sus credenciales válidas")
    public void elUsuarioIngresaSusCredencialesVálidas() {
        loginPage.enterEmail(TEST_EMAIL);
        loginPage.enterPassword(TEST_PASSWORD);
        loginPage.clickLoginButton();
    }

    @Entonces("el usuario es redirigido al dashboard principal")
    public void elUsuarioEsRedirigidoAlDashboardPrincipal() {
        String currentUrl = dashboardPage.getDriver().getCurrentUrl();
        Serenity.recordReportData().withTitle("URL actual").andContents(currentUrl);
        assertThat(currentUrl)
            .as("El usuario debe salir de la pantalla de login tras autenticarse")
            .doesNotContain("/login")
            .doesNotContain("/register");
    }

    @Dado("el usuario ha iniciado sesión en la aplicación")
    public void elUsuarioHaIniciadoSesiónEnLaAplicación() {
        loginPage.navigateTo();
        loginPage.enterEmail(TEST_EMAIL);
        loginPage.enterPassword(TEST_PASSWORD);
        loginPage.clickLoginButton();
    }

    @Cuando("el usuario navega a la sección de transacciones")
    public void elUsuarioNavegaALaSecciónDeTransacciones() {
        dashboardPage.navigateToTransactions();
    }

    @Y("el usuario crea una transacción con descripción {string} y monto {string}")
    public void elUsuarioCreaUnaTransacciónConDescripciónYMonto(String descripcion, String monto) {
        dashboardPage.clickNewTransaction();
        dashboardPage.fillDescription(descripcion);
        dashboardPage.fillAmount(monto);
        dashboardPage.selectFirstCategory();
        dashboardPage.saveTransaction();
    }

    @Entonces("la transacción {string} aparece en el listado")
    public void laTransacciónApareceEnElListado(String descripcion) {
        assertThat(dashboardPage.isTransactionVisible(descripcion))
            .as("La transacción '%s' debe aparecer en el listado", descripcion)
            .isTrue();
    }

    @Cuando("el usuario navega a la sección de reportes")
    public void elUsuarioNavegaALaSecciónDeReportes() {
        dashboardPage.navigateToReports();
    }

    @Entonces("el sistema muestra el resumen financiero")
    public void elSistemaMuestraElResumenFinanciero() {
        assertThat(dashboardPage.getDriver().getCurrentUrl())
            .as("La URL debe corresponder a la sección de reportes")
            .contains("dashboard");
    }

    @Cuando("el usuario cierra su sesión desde el menú de usuario")
    public void elUsuarioCierraSuSesiónDesdeElMenúDeUsuario() {
        dashboardPage.logout();
    }

    @Entonces("el usuario es redirigido a la página de inicio de sesión")
    public void elUsuarioEsRedirigidoALaPáginaDeInicioDeSesión() {
        assertThat(dashboardPage.isOnLoginPage())
            .as("El usuario debe ser redirigido a la página de inicio de sesión")
            .isTrue();
    }
}
