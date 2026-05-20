package com.hei;

public class Robot {
    private int x;
    private  int y;
    private  Direction direction;

    public Robot () {
        this.x = 0;
        this.y = 0;
        this.direction = Direction.NORD;
    }

    public Robot(int x, int y, Direction direction) {
        this.x = 0;
        this.y = 0;
        this.direction = direction;
    }

    public void avancer() {
        switch (direction) {
            case NORD :
                y++;
                break;
            case EST:
                x++;
                break;
            case SUD:
                y--;
                break;

            case OUEST:
                x--;
                break;
        }
    }

    public void tournerDroite() {
        switch (direction) {
            case NORD :
                direction = Direction.EST;
               break;

            case EST:
                direction = Direction.SUD;
                break;
            case  SUD:
                direction = Direction.OUEST;
                break;

            case OUEST:
                direction = Direction.NORD;
                break;

        }
    }

    public void afficher() {
        System.out.println("position (" + x + y + ") Direction " + direction);
    }

    public int getX () {
        return x;
    }

    public int getY() {
        return  y;
    }

    public Direction getDirection() {
        return  direction;
    }



}
