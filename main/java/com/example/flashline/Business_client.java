package com.example.flashline;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

public class Business_client extends AppCompatActivity {

    Business[] businesses;
    FirebaseDB db;
    int pressed;

    private FrameLayout frame;
    private BottleManager myBottleManage;

    public void toCongRep(View view){
            Intent toCongestionReportIntent = new Intent(this, CongestionReport.class);
            toCongestionReportIntent.putExtra("Pressed",businesses[pressed].getName());
            startActivity(toCongestionReportIntent);
    } // מעביר לרשימת הדיווחים.

    public void toList(View view){
        Intent toBusinessList = new Intent(this, BusinessesList.class);
        startActivity(toBusinessList);
    }// פעולה שמחזיקה למסך הקודם בעזרת החץ במעלה מסך.

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
            myBottleManage= new BottleManager(this);
            updateUI();
            frame.addView(myBottleManage);
    } // מקבלת את מימדי המסגרת של האנימציה
    // מייצרת את האנימציה ומגדירה את הקנבס למסגרת
    // הפעולה נקראת מעט אחרי פתיחת המסך על מנת לוודא שהקנבס הספיק להיטען.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_business_client);

        //relate to animation
        frame = findViewById(R.id.bottleFrame);

        //relate to business
        ImageView banner=findViewById(R.id.banner);
        pressed= getIntent().getIntExtra("businessPressed",0);
        if(pressed==0){
            banner.setImageResource(R.drawable.pastabanner);
        }
        else if(pressed==1){
            banner.setImageResource(R.drawable.meatbanner);
        }
        else if(pressed==2){
            banner.setImageResource(R.drawable.gymbanner);
        }
        else if(pressed==3){
            banner.setImageResource(R.drawable.superbanner);
        }
        else if(pressed==4){
            banner.setImageResource(R.drawable.pharmacybanner);
        }

        //get relevant data using our Firebase class
        MyCallback cb=new MyCallback() {
            @Override
            public void callback(Business[] businessesUpdate) {
                Log.d("Callback", "call back called");
                businesses=businessesUpdate;
                updateUI();

            }
        };
        db=new FirebaseDB(cb);
        businesses=db.getBusinesses();

    } // מסדרת את התמונה במעלה מסך בית העסק.
    // הקולבאק מעדכן את התצוגה ברגע שהתקבל שינוי בדאטהבייס.
    // מחלקת FirebaseDB תקרא לפעולה פה בעזרת המצביע שהיא מקבלת כאן.

    private void updateUI(){
        TextView myText=findViewById(R.id.tvPercent);
        myText.setText(businesses[pressed].getCurrCong());
        if (businesses[pressed].getCurrCong().equals("Moderate")) {
            myBottleManage.setCountDown(5);
        } else if (businesses[pressed].getCurrCong().equals("Heavy")) {
            myBottleManage.setCountDown(8);
        } else if (businesses[pressed].getCurrCong().equals("StandStill")) {
            myBottleManage.setCountDown(11);
        } else {
            myBottleManage.setCountDown(1);
        }
    }
    // מעדכנת את הכיתוב על העומס שקיים כרגע.
    // המחלקה האחראית על האנימציה מקבלת את מספר התמונות של הבקבוק שעליה להעביר.

}