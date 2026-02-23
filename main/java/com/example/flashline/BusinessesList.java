package com.example.flashline;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class BusinessesList extends AppCompatActivity {
    Intent toPastaIntent;
    public void toPasta(View view){
        toPastaIntent.putExtra("businessPressed",0);
        startActivity(toPastaIntent);
    }
    public void toMeat(View view){
        toPastaIntent.putExtra("businessPressed",1);
        startActivity(toPastaIntent);
    }
    public void toGym(View view){
        toPastaIntent.putExtra("businessPressed",2);
        startActivity(toPastaIntent);
    }
    public void toSuperMarket(View view){
        toPastaIntent.putExtra("businessPressed",3);
        startActivity(toPastaIntent);
    }
    public void toPharmacy(View view){
        toPastaIntent.putExtra("businessPressed",4);
        startActivity(toPastaIntent);
    } // מעביר את המשתמש למסך בתי העסקים עם אקסטרה שמציין איזה עסק מבוקש


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_businesses_list);
        toPastaIntent= new Intent(this, Business_client.class);
        Intent musicServiceIntent = new Intent(this, MyMusicService.class);
        this.startService(musicServiceIntent);

    }// מכין אינטנט למסך בתי העסקים ולשירות המוזיקה ומפעיל את שירות המוזיקה
}