package com.example.flashline;

import android.graphics.Bitmap;
import android.graphics.Canvas;

public class AnimatedBottle {
    private int x;          //x coordinate on screen
    private int y;          // y coordiante on screen
    private Bitmap myPic;   // A picture for the sprite


    AnimatedBottle(int xStart, int yStart, Bitmap pic){
        x=xStart;
        y=yStart;
        myPic=pic;
    }
    // מקבלת את הערכים של המיקום בו נצייר את הבקבוק, גודלו וגודל התמונה.

    public void draw(Canvas canvas) {
        canvas.drawBitmap(myPic, x, y, null);
    }
    // מציירת על הקנבס את הBitmap.

    public void setPic (Bitmap updPic){
        myPic = updPic;
    }
    // מחליפה את מקור התמונה על מנת לייצר את האנימציה.



}
