package com.example.noticeboard.domain;

import org.junit.jupiter.api.Test;

class jacocoTestTest {

    @Test
    public void addd() {
        jacocoTest test = new jacocoTest();
        int res = test.add(1, 2);
        assert res < 0 : "T";
    }

    @Test
    public void manyakk() {
        jacocoTest test = new jacocoTest();
        int res = test.manyak(2, 3);
        assert res == 3 : "T";
    }
}