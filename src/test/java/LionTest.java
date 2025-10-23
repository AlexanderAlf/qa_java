package com.example;

//import java.com.example.Feline;

//import org.junit.jupiter.api.Test;
import org.junit.Test;
//import org.mockito.Mockito;
import src.main.java.com.example.Feline;
import src.main.java.com.example.Lion;

import java.util.List;

import static org.junit.Assert.*;
//import static org.junit.jupiter.api.Assertions.*;
import static org.testng.AssertJUnit.assertTrue;

public class LionTest {

    @Test
    public void testDoesHaveMane() throws Exception {
        Feline feline = Mockito.mock(Feline.class);

        Lion maleLion = new Lion(feline, "Самец");
        assertTrue(maleLion.doesHaveMane());

        Lion femaleLion = new Lion(feline, "Самка");
        assertFalse(femaleLion.doesHaveMane());
    }

    @Test
    public void testGetKittens() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Mockito.when(feline.getKittens()).thenReturn(3);

        Lion lion = new Lion(feline, "Самец");
        assertEquals(3, lion.getKittens());
    }

    @Test
    public void testGetFood() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Mockito.when(feline.getFood("Хищник")).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion(feline, "Самец");
        List<String> food = lion.getFood();

        assertEquals(List.of("Животные", "Птицы", "Рыба"), food);
    }

    @Test
    public void testInvalidSex() {
        Feline feline = Mockito.mock(Feline.class);
        Exception exception = assertThrows(Exception.class, () -> {
            new Lion(feline, "Неправильный пол");
        });
        assertEquals("Используйте допустимые значения пола животного - самец или самка", exception.getMessage());
    }
}
