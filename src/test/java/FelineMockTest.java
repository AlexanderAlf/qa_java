package com.example;

import org.junit.jupiter.api.Test;
import src.main.java.com.example.Feline;

import java.util.List;

import static org.mockito.Mockito.*;

public class FelineMockTest {

    @Test
    public void testFelineMock() throws Exception {
        Feline felineMock = mock(Feline.class);
        when(felineMock.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        when(felineMock.getFamily()).thenReturn("Кошачьи");

        List<String> food = felineMock.eatMeat();
        String family = felineMock.getFamily();

        System.out.println(food);
        System.out.println(family);
    }

}