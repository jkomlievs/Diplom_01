import org.example.Bun;
import org.example.Burger;
import org.example.Ingredient;
import org.example.IngredientType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;


import static org.junit.jupiter.api.Assertions.assertEquals;

    public class BurgerGetReceiptTest {

        @DisplayName("Проверка корректного формирования чека в Burger.getReceipt()")
        @ParameterizedTest(name = "Тест #{index} — булка: {0}, ингредиенты: {1}")
        @MethodSource("testData")
        void testGetReceipt(Bun bun, List<Ingredient> ingredients, String expectedReceipt) {
            Burger burger = new Burger();
            burger.setBuns(bun);
            ingredients.forEach(burger::addIngredient);

            String actualReceipt = burger.getReceipt()
                    .replace("\r\n", System.lineSeparator());
            String expectedNormalized = expectedReceipt
                    .replace("\r\n", System.lineSeparator());

            assertEquals(expectedNormalized, actualReceipt);
        }

        static Stream<Arguments> testData() {
            return Stream.of(
                    org.junit.jupiter.params.provider.Arguments.of(
                            new Bun("black bun", 100f),
                            List.of(
                                    new Ingredient(IngredientType.SAUCE, "sour cream", 200f),
                                    new Ingredient(IngredientType.FILLING, "cutlet", 100f),
                                    new Ingredient(IngredientType.FILLING, "dinosaur", 200f)
                            ),
                            "(==== black bun ====)" + System.lineSeparator() +
                                    "= sauce sour cream =" + System.lineSeparator() +
                                    "= filling cutlet =" + System.lineSeparator() +
                                    "= filling dinosaur =" + System.lineSeparator() +
                                    "(==== black bun ====)" + System.lineSeparator() +
                                    System.lineSeparator() +
                                    "Price: 700,000000" + System.lineSeparator()
                    ),
                    org.junit.jupiter.params.provider.Arguments.of(
                            new Bun("white bun", 1f),
                            List.of(
                                    new Ingredient(IngredientType.FILLING, "cutlet", 0.5f),
                                    new Ingredient(IngredientType.SAUCE, "chili sauce", 4f),
                                    new Ingredient(IngredientType.FILLING, "sausage", 1f)
                            ),
                            "(==== white bun ====)" + System.lineSeparator() +
                                    "= filling cutlet =" + System.lineSeparator() +
                                    "= sauce chili sauce =" + System.lineSeparator() +
                                    "= filling sausage =" + System.lineSeparator() +
                                    "(==== white bun ====)" + System.lineSeparator() +
                                    System.lineSeparator() +
                                    "Price: 7,500000" + System.lineSeparator()
                    ),
                    org.junit.jupiter.params.provider.Arguments.of(
                            new Bun("red bun", 1f),
                            List.of(
                                    new Ingredient(IngredientType.SAUCE, "hot sauce", 5.5f),
                                    new Ingredient(IngredientType.FILLING, "sausage", 14.5f),
                                    new Ingredient(IngredientType.FILLING, "dinosaur", 200f)
                            ),
                            "(==== red bun ====)" + System.lineSeparator() +
                                    "= sauce hot sauce =" + System.lineSeparator() +
                                    "= filling sausage =" + System.lineSeparator() +
                                    "= filling dinosaur =" + System.lineSeparator() +
                                    "(==== red bun ====)" + System.lineSeparator() +
                                    System.lineSeparator() +
                                    "Price: 222,000000" + System.lineSeparator()
                    )
            );
        }
}