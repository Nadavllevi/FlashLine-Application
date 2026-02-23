package com.example.flashline;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

public class QueueStatusAdmin extends AppCompatActivity {

    Business[] businesses;
    FirebaseDB db;
    int pressed;

    public void toCongRep(View view){
        Intent toCongestionReportIntent = new Intent(this, CongestionReport.class);
        toCongestionReportIntent.putExtra("Pressed",businesses[pressed].getName());
        toCongestionReportIntent.putExtra("fromAdmin",1);
        startActivity(toCongestionReportIntent);
    }
    // מעבירה למסך דיווח העומס.
    // מעבירה Extra שידע איזה בית עסק וExtra נוסף שישמש למנוע מהבעלים להגיע לרשימת בתי העסק.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_queue_status_admin);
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
            public void callback(Business[] businesses) {
                Log.d("Callback", "call back called");
                updateUI();

            }
        };
        db=new FirebaseDB(cb);
        businesses=db.getBusinesses();
        updateUI();
    }
    // מסדרת את התמונה במעלה מסך בית העסק.
    // הקולבאק מעדכן את התצוגה ברגע שהתקבל שינוי בדאטהבייס.
    // מחלקת FirebaseDB תקרא לפעולה פה בעזרת המצביע שהיא מקבלת כאן.

    private void updateUI(){
        TextView myText=findViewById(R.id.tvBusPercent);
        myText.setText(businesses[pressed].getCurrCong());
    }
    // משנה את הטקסט המראה את מצב העומס העדכני.

    public void reset(View view){
        businesses[pressed].getMyRef().removeValue();
    }
    // מוחקת את הדיווחים הקיימים לבית העסק.
}