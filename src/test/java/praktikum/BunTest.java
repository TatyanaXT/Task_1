package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BunTest {

    Bun bun = new Bun("black", 15);

    @Test
    @DisplayName("getName - проверка получения наименования")
    void getNameTest() {
        assertEquals("black", bun.getName());
    }

    @Test
    @DisplayName("getPrice - проверка получения стоимости")
    void getPriceTest() {
        assertEquals(15, bun.getPrice());
    }
}