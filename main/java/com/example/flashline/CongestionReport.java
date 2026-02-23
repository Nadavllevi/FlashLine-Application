package com.example.flashline;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import com.example.flashline.R;
import com.example.flashline.Report;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class CongestionReport extends AppCompatActivity {

    FirebaseDatabase database = FirebaseDatabase.getInstance("https://flashline-deb8e-default-rtdb.europe-west1.firebasedatabase.app/");
    DatabaseReference myRef= database.getReference();
    String reportType="";

    public void toList(View view){
        Intent toBusinessList = new Intent(this, BusinessesList.class);
        startActivity(toBusinessList);
    }
    // כפתור המאפשר לחזור לרשימת בתי העסקים.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_congestion_report);
        int isFromAdmin= getIntent().getIntExtra("fromAdmin",0);
        if (isFromAdmin==1){
            ImageView back=findViewById(R.id.backButton);
            back.setVisibility(View.GONE);
        }
    }
    // הפעולה בודקת האם המשתמש הוא בעל עסק, ולכן יש להסתיר ממנו את החץ המחזיר לרשימת בתי העסקים.

    public void getReport (View view){
        RadioGroup report= findViewById(R.id.RadioGroup);
        int radioId= report.getCheckedRadioButtonId();
        RadioButton currCong=findViewById(radioId);
        reportType=currCong.getText().toString();
    }
    // הפעולה מקבלת את הכפתור שעליו לחץ המשתמש ומציבה בתכונה את רמת העומס שנלחצה.

    public void submitReport(View view){
        String reportTo=getIntent().getStringExtra("Pressed"); // מקבלת את השם של בית העסק
        DatabaseReference reportsRef = myRef.child(reportTo);
        DatabaseReference newPostRef = reportsRef.push();
        Report r= new Report(System.currentTimeMillis(),reportType);
        r.id = newPostRef.getKey();
        newPostRef.setValue(r);
    }
    // הפעולה מקבלת את בית העסק שנבחר בהתחלה לדווח עליו.
    // מייצרת מופע של דיווח עם הזמן הנוכחי בו דווח והסוג של הדיווח.
    // הפעולה נכנסת לענף של בית העסק מייצרת דיווח חדש, ומשנה את ערכו למופע שייצרה.
}