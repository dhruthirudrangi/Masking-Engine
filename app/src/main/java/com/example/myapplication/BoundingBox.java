package com.example.myapplication;

public class BoundingBox {
    public int x, y, width, height;
    public String type; // Optional, e.g., "OTP", "Face"

    public BoundingBox(int x, int y, int width, int height, String type) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.type = type;
    }
}


