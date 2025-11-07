import org.example.Ingredient;

import org.example.IngredientType;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ingredientTest {

    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {IngredientType.SAUCE, "hot sauce", 100},
                {IngredientType.SAUCE, "sour cream", 200},
                {IngredientType.SAUCE, "chili sauce", 300},
                {IngredientType.FILLING, "cutlet", 100},
                {IngredientType.FILLING, "dinosaur", 200},
                {IngredientType.FILLING, "sausage", 300},
        });
    }
    @ParameterizedTest
    @MethodSource("data")
    void ingredientPropertiesTest(IngredientType type, String name, float price) {

        Ingredient ingredient = mock(Ingredient.class);

        when(ingredient.getType()).thenReturn(type);
        when(ingredient.getName()).thenReturn(name);
        when(ingredient.getPrice()).thenReturn(price);

        assertEquals(type, ingredient.getType(), "Тип ингредиента неверен");
        assertEquals(name, ingredient.getName(), "Имя ингредиента неверно");
        assertEquals(price, ingredient.getPrice(), "Цена ингредиента неверна");
    }
}

