import org.junit.jupiter.api.Test;
import com.example.Feline; // Исправленный импорт

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class FelineMockTest {

    @Test
    public void testFelineMock() throws Exception {
        // Создание мока для класса Feline
        Feline felineMock = mock(Feline.class);

        // Настройка поведения мока
        when(felineMock.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        when(felineMock.getFamily()).thenReturn("Кошачьи");

        // Вызов методов мока
        List<String> food = felineMock.eatMeat();
        String family = felineMock.getFamily();

        // Проверка результатов с помощью assertions
        assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
        assertEquals("Кошачьи", family);
    }
}
