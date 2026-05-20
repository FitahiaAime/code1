package com.hei;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestRobot {

    @Test
    public void TestConstructeurParDefaut() {
        Robot robot = new Robot();

        assertEquals(0, robot.getX());
        assertEquals(0, robot.getY());
        assertEquals(Direction.NORD, robot.getDirection());
    }

    @Test
    public void TesteAvancerNORD() {
        Robot robot = new Robot();
        robot.avancer();
        assertEquals(1, robot.getY());
        assertEquals(0, robot.getX());
    }




}
