package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class IngredientTest {

    Ingredient ingredient = new Ingredient(IngredientType.FILLING, "cucumber", 150);

    @Mock
    private IngredientType ingredientType;

    @Test
    @DisplayName("getPrice - проверка получения стоимости")
    void getPriceTest() {
        assertEquals(150, ingredient.getPrice());
    }

    @Test
    @DisplayName("getName - проверка получения наименования")
    void getNameTest() {
        assertEquals("cucumber", ingredient.getName());
    }

    @Test
    @DisplayName("getType - проверка получения типа")
    void getTypeTest() {
        assertEquals(IngredientType.FILLING, ingredient.getType());
    }
}