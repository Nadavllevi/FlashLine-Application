package com.example.flashline;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

public class BottleManager extends SurfaceView implements Runnable {


    private Canvas canvas; // קנבס עליו ניתן לצייר ולשנות תצוגה בקלות.
    private SurfaceHolder holder;

    // שומר מקום שנועל את הקנבס, מאפשר לשלוט בגודל המשטח,
    // לשנות את התוכן שלו (הפיקסלים) ולעקוב אחרי השינויים בו.

    private Paint paint; // צייר שאחראי לציור הרקע הלבן על הקנבס.
    private Thread thread; // מאפשר להשהות את תהליך החלפת התמונות לשם המחשת המילוי.
    private int countdown=0; // סופר לאחור את התמונות ויודע כמה נותר להחליף בהתאם לעומס.
    Bitmap [] bottlesPicsArr; // מערך המחזיק את התמונות של הבקבוקים היוצרים את האנימציה.
    AnimatedBottle myBottle; // התבנית שמדביקה את הBitmap על הקנבס ומחליפה את התמונות.


    public BottleManager(Context context){
        super(context);
        canvas= new Canvas();
        holder= getHolder();

        paint=new Paint();
        paint.setColor(Color.WHITE);
        bottlesPicsArr=new Bitmap[11];
        bottlesPicsArr[0]= BitmapFactory.decodeResource(getResources(),R.drawable.zero_percent);
        bottlesPicsArr[1]= BitmapFactory.decodeResource(getResources(),R.drawable.ten_percent);
        bottlesPicsArr[2]= BitmapFactory.decodeResource(getResources(),R.drawable.twenty_percent);
        bottlesPicsArr[3]= BitmapFactory.decodeResource(getResources(),R.drawable.thirty_percent);
        bottlesPicsArr[4]= BitmapFactory.decodeResource(getResources(),R.drawable.fourty_percent);
        bottlesPicsArr[5]= BitmapFactory.decodeResource(getResources(),R.drawable.fifty_percent);
        bottlesPicsArr[6]= BitmapFactory.decodeResource(getResources(),R.drawable.sixty_percent);
        bottlesPicsArr[7]= BitmapFactory.decodeResource(getResources(),R.drawable.seventy_percent);
        bottlesPicsArr[8]= BitmapFactory.decodeResource(getResources(),R.drawable.eighty_percent);
        bottlesPicsArr[9]= BitmapFactory.decodeResource(getResources(),R.drawable.ninety_percent);
        bottlesPicsArr[10]= BitmapFactory.decodeResource(getResources(),R.drawable.hundred_percent);

        myBottle= new AnimatedBottle(0,0,bottlesPicsArr[0]);
        thread= new Thread(this);
        thread.start();
    }
    // מייצרת קנבס חדש ושומר מקום, וצייר לבן שיצבע בהמשך את הקנבס.
    // מייצרת מערך של התמונות לפי הסדר של הבקבוק ממצב ריק למלא על מנת להחליפן בקלות.
    // שולחת את התמונה הראשונה למחלקת הבקבוק וכשתצייר את הבקבוק יופיע תחילה הבקבוק הריק.
    //  לבסוף הפעולה מפעילה את הThread שישלוט על החלפת התמונות.

    private void drawSurface(){
        if (holder.getSurface().isValid()){
            canvas= holder.lockCanvas();
            canvas.drawPaint(paint);
            myBottle.draw(canvas);
            holder.unlockCanvasAndPost(canvas);
        }
    }
    // המחלקה נקראת על ידי הThread.
    // נועלת את הקנבס בעזרת שומר המקום, מציירת על הקנבס רקע לבן בעזרת הצייר.
    // קוראת לפעולת draw במחלקת הבקבוק המציירת את הBitmap הרלוונטי ששמור בתכונה של מחלקת הבקבוק.

    public void setCountDown(int c){
        if (countdown==0){
            countdown = c;
        }
    }
    // מקבלת את מספר התמונות שיש להחליף.
    // כאן בולטת חשיבות הThread אשר רץ ברקע ומגיב לשינויים בערכי המחלקה בזמן שהם קורים.

    @Override
    public void run(){
        int i=0;
        while(true){
            if (countdown>0){
                myBottle.setPic(bottlesPicsArr[i]);
                drawSurface();
                countdown--;
                i++;
            }
            else{
                i=0;
            }

            try {
                thread.sleep(300);
            }
            catch (InterruptedException e){
                Log.d("Error happend","Error happend");
            }
        }
    }
    //הפעולה מתבצעת על ידי Thread נפרד.
    // זה מאפשר לה לשנות כל 300 מיליוניות השניה תמונה ולחזור על עצמה.
    // כל עוד הספירה לאחור של מספר התמונות גדול מ0 היא מחליפה תמונה, מקטינה את הספירה לאחור ומגדילה את מיקום התמונה שיש להחליף.
    // כשאין תמונות להחליף הפעולה תגיע לelse וכך נדע שבפעם הבאה מתחילים שוב מהתמונה הראשונה.

    // בפעם הראשונה היא מחליפה את התמונה הראשונה שוב לתמונה הראשונה ורק אז ממשיכה,
    // לכן הספירה לאחור של התמונות צריכה להיות גדולה ב1 ממספר התמונות שיש להעביר.
}
