package praktikum;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@ExtendWith(MockitoExtension.class)
class BurgerTest {

    @Mock
    private Bun bun;

    @Mock
    private Ingredient ingredient1;

    @Mock
    private Ingredient ingredient2;

    // Определяем получение стоимости булки
    private void stubBunPrice(Bun bunMock, float bunPrice) {
        when(bunMock.getPrice()).thenReturn(bunPrice);
    }

    // Определяем получение названия булки
    private void stubBunName(Bun bunMock, String name, float price) {
        when(bunMock.getName()).thenReturn(name);
        stubBunPrice(bunMock, price);
    }

    private void stubIngredient(Burger burger, Ingredient ingredient,
                                String name, IngredientType type, float price) {
        when(ingredient.getName()).thenReturn(name);
        when(ingredient.getType()).thenReturn(type);
        when(ingredient.getPrice()).thenReturn(price);
        burger.addIngredient(ingredient);
    }


    @Test
    @DisplayName("setBuns - проверка добавления булки")
    void setBunsTest() {
        Burger burger = new Burger();
        burger.setBuns(bun);

        assertSame(bun, burger.bun);
    }

    @Test
    @DisplayName("addIngredient - проверка добавления ингредиентов")
    void addIngredientTest() {
        Burger burger = new Burger();
        burger.addIngredient(ingredient1);

        assertEquals(1, burger.ingredients.size());
        assertSame(ingredient1, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("removeIngredient - проверка удаления ингредиентов")
    void removeIngredientTest() {
        Burger burger = new Burger();
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        burger.removeIngredient(0);

        assertEquals(1, burger.ingredients.size());
        assertSame(ingredient2, burger.ingredients.get(0));
    }

    @Test
    @DisplayName("moveIngredient - проверка перемещения ингредиентов")
    void moveIngredientTest() {
        Burger burger = new Burger();
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        List<Ingredient> expected = new ArrayList<>();
        expected.add(ingredient2);
        expected.add(ingredient1);

        burger.moveIngredient(0, 1);

        assertEquals(expected, burger.ingredients);
    }

    static Stream<Arguments> getPriceTestData() {
        return Stream.of(
                Arguments.of(100, 0, 0, 200),
                Arguments.of(0, 10, 20, 30),
                Arguments.of(5, 5, 5, 20),
                Arguments.of(0, 0, 0, 0)
        );
    }

    @ParameterizedTest
    @MethodSource("getPriceTestData")
    @DisplayName("getPrice - проверка подсчета стоимости бургера")
    void getPriceCalculatingTest(float bunPrice, float ing1Price,
                                 float ing2Price, float expected) {
        Burger burger = new Burger();
        burger.setBuns(bun);
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        stubBunPrice(bun, bunPrice);
        when(ingredient1.getPrice()).thenReturn(ing1Price);
        when(ingredient2.getPrice()).thenReturn(ing2Price);

        float actual = burger.getPrice();
        assertEquals(expected, actual);
    }

    @ParameterizedTest
    @MethodSource("getPriceTestData")
    @DisplayName("getPrice - проверка вызова методов")
    void getPriceMethodsTest(float bunPrice, float ing1Price,
                             float ing2Price) {
        Burger burger = new Burger();
        burger.setBuns(bun);
        burger.addIngredient(ingredient1);
        burger.addIngredient(ingredient2);

        stubBunPrice(bun, bunPrice);
        when(ingredient1.getPrice()).thenReturn(ing1Price);
        when(ingredient2.getPrice()).thenReturn(ing2Price);

        burger.getPrice();

        verify(bun).getPrice();
        verify(ingredient1).getPrice();
        verify(ingredient2).getPrice();
    }

    static Stream<Arguments> getReceiptTestData() {
        return Stream.of(
                Arguments.of("White Bun", 50f, "Chili", IngredientType.SAUCE, 5f, "Beef", IngredientType.FILLING, 20f),
                Arguments.of("Black Bun", 100f, "Cheese", IngredientType.FILLING, 15f, null, null, 0f)
        );
    }

    @ParameterizedTest
    @MethodSource("getReceiptTestData")
    @DisplayName("getReceipt - проверка содержимого чека")
    void getReceiptContentTest(String bunName, float bunPrice,
                               String ing1Name, IngredientType ing1Type, float ing1Price,
                               String ing2Name, IngredientType ing2Type, float ing2Price) {
        Burger burger = new Burger();
        burger.setBuns(bun);

        stubBunName(bun, bunName, bunPrice);
        stubIngredient(burger, ingredient1, ing1Name, ing1Type, ing1Price);;

        if (ing2Name != null) {
            stubIngredient(burger, ingredient2, ing2Name, ing2Type, ing2Price);
        }

        String receipt = burger.getReceipt();

        assertTrue(receipt.startsWith(String.format("(==== %s ====)%n", bunName)));
        assertTrue(receipt.contains(String.format("= %s %s =%n", ing1Type.toString().toLowerCase(), ing1Name)));

        if (ing2Name != null) {
            assertTrue(receipt.contains(String.format("= %s %s =%n", ing2Type.toString().toLowerCase(), ing2Name)));
        }
    }

    @Test
    @DisplayName("getReceipt - проверка вызовов методов")
    void getReceiptMethodsTest() {
        Burger burger = new Burger();
        burger.setBuns(bun);
        stubBunName(bun, "Test Bun", 100f);
        stubIngredient(burger, ingredient1, "Test Sauce", IngredientType.SAUCE, 10f);

        burger.getReceipt();

        verify(bun, times(2)).getName();
        verify(bun).getPrice();
        verify(ingredient1).getName();
        verify(ingredient1).getType();
        verify(ingredient1).getPrice();
    }

}

