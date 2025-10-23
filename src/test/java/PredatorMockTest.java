import com.example.Predator;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PredatorMockTest {

    @Test
    public void testPredatorMock() throws Exception {
        Predator predatorMock = mock(Predator.class);
        when(predatorMock.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        List<String> food = predatorMock.eatMeat();
        System.out.println(food);
    }
}
