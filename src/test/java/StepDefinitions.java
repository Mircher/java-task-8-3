import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StepDefinitions {

    private final CircleCalculator calculator = new CircleCalculator();

    private double radius;
    private double result;
    private Exception exception;

    @Дано("радиус круга {double}")
    public void радиусКруга(double radius) {
        this.radius = radius;
    }

    @Когда("пользователь вычисляет площадь круга")
    public void пользовательВычисляетПлощадьКруга() {
        result = calculator.calculateArea(radius);
    }

    @Когда("пользователь пытается вычислить площадь круга")
    public void пользовательПытаетсяВычислитьПлощадьКруга() {
        exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateArea(radius)
        );
    }

    @Тогда("результат должен быть {int}.{int}")
    public void результатДолженБыть(int wholePart, int fractionalPart) {
        double expected = Double.parseDouble(wholePart + "." + fractionalPart);

        assertEquals(expected, result, 0.01);
    }


    @Тогда("должна возникнуть ошибка {string}")
    public void должнаВозникнутьОшибка(String expectedMessage) {
        assertEquals(expectedMessage, exception.getMessage());
    }
}
