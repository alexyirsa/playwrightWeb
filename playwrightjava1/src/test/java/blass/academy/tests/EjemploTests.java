package blass.academy.tests;

import blass.academy.utils.BaseTest;
import com.microsoft.playwright.Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EjemploTests extends BaseTest {
    
    @BeforeEach
    public void beforeAll(Page page) {
        //page.navigate("/");
    }
    
    @Test
    public void ejemploTest(Page page) {
        //navegando a la pagina
        page.navigate("/login");
    }

        @Test
    public void ejemplo2Test(Page page) {
        //navegando a la pagina
        page.navigate("/register");
    }

        @Test
    public void ejemplo3Test(Page page) {
        //navegando a la pagina
        page.navigate("/multi-write");
        page.pause();
    }
}
