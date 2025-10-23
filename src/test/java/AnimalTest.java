package com.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.*;

//import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.testng.internal.invokers.Arguments;
import src.main.java.com.example.Animal;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class AnimalTest {

    @ParameterizedTest
    @MethodSource("provideAnimalKinds")
    public void testGetFood(String animalKind, List<String> expectedFood) throws Exception {
        Animal animal = new Animal();
        List<String> food = animal.getFood(animalKind);

        assertEquals(expectedFood, food);
    }

    private static Stream<Arguments> provideAnimalKinds() {
        return Stream.of(
                Arguments.of("Травоядное", List.of("Трава", "Различные растения")),
                Arguments.of("Хищник", List.of("Животные", "Птицы", "Рыба"))
        );
    }
}
