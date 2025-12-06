package com.example.demo.product.usecase;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.modulith.test.ApplicationModuleTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ApplicationModuleTest
class SomeCoolStuffTest {

    @Autowired
    private SomeCoolStuff underTest;

    @Test
    void testSomeCoolStuff() {
        assertEquals("Some cool stuff", underTest.doSomething());
    }
}