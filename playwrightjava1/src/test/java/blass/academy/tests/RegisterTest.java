package blass.academy.tests;

import static org.junit.jupiter.api.Assertions.assertAll;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import blass.academy.utils.BaseTest;

class RegisterTest extends BaseTest {

    @BeforeEach
    void setup(Page page) {
        page.navigate("/register");
    }

    @Test
    void uiTest(Page page) {
    
        var checkboxDeportes = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Deportes"));
        final var checkboxVideoJuegos = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Videojuegos"));
        final var checkboxLibros = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Libros"));
        final var checkboxPeliculas = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Peliculas"));

        final var radioDiario = page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("Diario"));
        final var radioSemanal = page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("Semanal"));
        final var radioMensual = page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("Mensual"));

        final var buttonSubmit = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Registrar"));

        assertAll(
            () -> assertThat(checkboxDeportes).isVisible(),
            () -> assertThat(checkboxDeportes).not().isChecked(),
            () -> assertThat(checkboxVideoJuegos).isVisible(),
            () -> assertThat(checkboxVideoJuegos).not().isChecked(),
            () -> assertThat(checkboxLibros).isVisible(),
            () -> assertThat(checkboxLibros).not().isChecked(),
            () -> assertThat(checkboxPeliculas).isVisible(),
            () -> assertThat(checkboxPeliculas).not().isChecked(),

            () -> assertThat(radioDiario).isVisible(),
            () -> assertThat(radioDiario).not().isChecked(),
            () -> assertThat(radioSemanal).isVisible(),
            () -> assertThat(radioSemanal).not().isChecked(),
            () -> assertThat(radioMensual).isVisible(),
            () -> assertThat(radioMensual).not().isChecked(),

            () -> assertThat(buttonSubmit).isVisible(),
            () -> assertThat(buttonSubmit).not().isEnabled()
        );

    }

    @Test
    void radioSemanalSeleccionado(Page page) {
        final var radioSemanal = page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("Semanal"));
        radioSemanal.check();
        assertThat(radioSemanal).isChecked();
    }

    @Test
    void checkboxDeportesSeleccionado(Page page) {
        final var checkboxDeportes = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("Deportes"));
        checkboxDeportes.check();
        assertThat(checkboxDeportes).isChecked();
    }

}
