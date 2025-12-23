import org.example.Bun;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class BunTest {

    public String name;
    public float price;


        @ParameterizedTest
        @CsvSource({
                "black bun, 100",
                "white bun, 200",
                "red bun, 300",
                "crater bun, 450",
                "fluorescent bun, 500"
        })
        void testBun(String name, float price) {
            Bun bun = new Bun(name, price);
            assertEquals(name, bun.getName());
            assertEquals(price, bun.getPrice());
        }
}







