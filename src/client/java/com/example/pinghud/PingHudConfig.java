package com.example.pinghud;

public class PingHudConfig {

    public static boolean hudEnabled = true;
    public static boolean dynamicColor = true;
    public static boolean brackets = false;

    public enum Position {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        MIDDLE_LEFT,
        MIDDLE_RIGHT
    }

    public static Position position = Position.TOP_LEFT;
}
