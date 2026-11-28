package praktikum;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BunTest {

    @ParameterizedTest(name = "Название булочки: \"{0}\"")
    @CsvSource({
            "black bun",
            "white bun",
            "red bun",
            "''"
    })
    @DisplayName("Конструктор сохраняет название булочки")
    void constructorShouldStoreName(String name) {
        Bun bun = new Bun(name, 100.0f);

        assertEquals(name, bun.getName());
    }

    @ParameterizedTest(name = "Цена булочки: {0}")
    @CsvSource({
            "100",
            "200",
            "300",
            "0"
    })
    @DisplayName("Конструктор сохраняет цену булочки")
    void constructorShouldStorePrice(float price) {
        Bun bun = new Bun("black bun", price);

        assertEquals(price, bun.getPrice());
    }
}
