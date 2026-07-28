package blass.academy.tests;

import static org.junit.jupiter.api.Assertions.assertAll;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import blass.academy.utils.BaseTest;

public class LoginTest extends BaseTest {
    
    @BeforeEach
    public void beforeAll(Page page) {
        page.navigate("/login");
    }
    
    @Test
    public void credencialesInvalidas(Page page) {
        //page.pause();
        page.getByTestId("username-input").fill("blass");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Clave")).fill("academy");
        page.getByTestId("submit-button").click();
        
        assertThat(page.getByRole(AriaRole.ALERT)).hasText("Usuario o clave incorrectos. Intente de nuevo.");
    }

    @Test
    public void uiTest(Page page) {

        final var inputLogin = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Usuario"));
        final var inputClave = page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Clave"));
        final var buttonLogin = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Ingresar"));
        final var titulo = page.locator(".blass-title, .blass-tittle");

        assertAll(
            () -> assertThat(inputLogin).isVisible(),
            () -> assertThat(inputLogin).isEnabled(),
            () -> assertThat(inputClave).isVisible(),
            () -> assertThat(inputClave).isEnabled(),
            () -> assertThat(buttonLogin).isVisible(),
            () -> assertThat(buttonLogin).not().isEnabled(),
            () -> assertThat(titulo).hasText("Login"),
            () -> assertThat(titulo).isVisible()
        );
    }

    @Test
    public void credencialesValidas(Page page) {
        page.getByTestId("username-input").fill("blass_academy");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Clave")).fill("web_blass");
        page.getByTestId("submit-button").click();

        final var titulo = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Login Exitoso"));
        final var parrafo = page.locator("h2.blass-title");
        final var button = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Logout"));

        assertAll(
            () -> assertThat(titulo).isVisible(),
            () -> assertThat(titulo).hasText("Login Exitoso"),
            () -> assertThat(parrafo).isVisible(),
            () -> assertThat(button).isVisible(),
            () -> assertThat(button).isEnabled()
        );     //assertThat(page).hasURL("/home");
    }

    @Test
    public void logoutTest(Page page){
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Usuario")).fill("blass_academy");
        page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Clave")).fill("web_blass");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Ingresar")).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Logout")).click();

        assertThat(page.locator("h2.blass-title")).hasText("Login");
    }

}
