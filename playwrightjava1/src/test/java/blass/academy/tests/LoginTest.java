package blass.academy.tests;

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

}
