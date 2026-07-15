package blass.academy.tests;

import blass.academy.utils.BaseTest;
import com.microsoft.playwright.Page;
import org.junit.jupiter.api.Test;

public class EjemploTests extends BaseTest {
    @Test
    public void ejemploTest(Page page) {
        //navegando a la pagina
        page.navigate("/");
    }
}
