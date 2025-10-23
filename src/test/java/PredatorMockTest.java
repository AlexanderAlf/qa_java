package com.example;

import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import java.util.List;

public class PredatorMockTest {

    @Test
    public void testPredatorMock() throws Exception {
        Predator predatorMock = mock(Predator.class);
        when(predatorMock.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        List<String> food = predatorMock.eatMeat();
        System.out.println(food);
    }
}
