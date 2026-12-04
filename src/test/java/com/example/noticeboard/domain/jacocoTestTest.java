package com.example.noticeboard.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class jacocoTestTest {

    @Test
    public void addd() {
        jacocoTest test = new jacocoTest();
        assertEquals(3, test.add(1, 2));
    }

    @Test
    public void minuu() {
        jacocoTest test = new jacocoTest();
        assertEquals(-1, test.minu(2, 3));
    }

    @Test
    public void manyakk() {
        jacocoTest test = new jacocoTest();
        assertEquals(3, test.manyak(2, 3)); // else 분기
        assertEquals(3, test.manyak(3, 2)); // if 분기
    }
}
