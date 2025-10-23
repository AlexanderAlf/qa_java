package com.example;
//import com.example.Feline;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import src.main.java.com.example.Cat;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CatTest {

    @Test
    public void testGetSound() {
        src.main.java.com.example.Feline feline = Mockito.mock(src.main.java.com.example.Feline.class);
        Cat cat = new Cat(feline);

        assertEquals("Мяу", cat.getSound());
    }

    @Test
    public void testGetFood() throws Exception {
        src.main.java.com.example.Feline feline = Mockito.mock(src.main.java.com.example.Feline.class);
        Mockito.when(feline.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Cat cat = new Cat(feline);
        List<String> food = cat.getFood();

        assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
    }
}
