import org.example.Bun;
import org.example.Burger;
import org.example.Ingredient;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mockito;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Проверка метода Burger.getPrice()")
public class BurgerGetPriceTest {

    private static final float DELTA = 0.01f;

    @ParameterizedTest(name = "Тест #{index}: ожидаемая цена = {2}")
    @MethodSource("testData")
    void testGetPrice(Bun bun, Ingredient[] ingredients, float expectedPrice) {
        Burger burger = new Burger();
        burger.setBuns(bun);
        for (Ingredient ingredient : ingredients) {
            burger.addIngredient(ingredient);
        }

        float actualPrice = burger.getPrice();
        assertEquals(expectedPrice, actualPrice, DELTA,
                "Цена рассчитана неверно для набора ингредиентов");
    }

    static Stream<org.junit.jupiter.params.provider.Arguments> testData() {
        // Мокаем булку
        Bun bun = Mockito.mock(Bun.class);
        Mockito.when(bun.getPrice()).thenReturn(1.0f);

        // Мокаем ингредиенты
        Ingredient ingredient1 = Mockito.mock(Ingredient.class);
        Mockito.when(ingredient1.getPrice()).thenReturn(0.5f);

        Ingredient ingredient2 = Mockito.mock(Ingredient.class);
        Mockito.when(ingredient2.getPrice()).thenReturn(0.8f);

        return Stream.of(
                org.junit.jupiter.params.provider.Arguments.of(bun, new Ingredient[]{}, 2.0f),
                org.junit.jupiter.params.provider.Arguments.of(bun, new Ingredient[]{ingredient1}, 2.5f),
                org.junit.jupiter.params.provider.Arguments.of(bun, new Ingredient[]{ingredient1, ingredient2}, 3.3f)
        );
    }
}