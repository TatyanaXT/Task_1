package praktikum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IngredientTypeTest {

    @Test
    public void fillingTest() {
        assertNotNull(IngredientType.FILLING);
    }

    @Test
    public void sauceTest() {
        assertNotNull(IngredientType.SAUCE);
    }
}