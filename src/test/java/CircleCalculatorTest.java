import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CircleCalculatorTest {

    private final CircleCalculator calculator = new CircleCalculator();

    @Test
    public void testCalculateAreaWithRadiusFive() {
        double result = calculator.calculateArea(5);

        assertEquals(78.54, result, 0.01);
    }

    @Test
    public void testCalculateAreaWithRadiusZero() {
        double result = calculator.calculateArea(0);

        assertEquals(0, result, 0.01);
    }

    @ParameterizedTest
    @CsvSource({
            "1, 3.14",
            "2, 12.57",
            "3, 28.27",
            "4, 50.27",
            "5, 78.54"
    })
    public void testCalculateAreaWithDifferentRadius(double radius, double expectedArea) {
        double result = calculator.calculateArea(radius);

        assertEquals(expectedArea, result, 0.01);
    }

    @Test
    public void testCalculateAreaWithNegativeRadius() {
        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateArea(-1)
        );
    }
}