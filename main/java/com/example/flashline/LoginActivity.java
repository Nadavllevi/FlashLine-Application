package com.example.flashline;

import static com.example.flashline.checkMail.isMail;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;


import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;


public class LoginActivity extends AppCompatActivity {
    // [START declare_auth]
    private FirebaseAuth mAuth;
    private static final String TAG = "EmailPassword";
    // [END declare_auth]

    public void toRegister(View view){
        Intent toRegisterIntent = new Intent(this, RegisterActivity.class);
        startActivity(toRegisterIntent);
    }
    // מעבירה למסך ההרשמה בלחיצה על הכפתור המתאים.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        // [START initialize_auth]
        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();
        FirebaseDB fb=new FirebaseDB();
        // [END initialize_auth]
    }
    // מתחילה להביא את המידע מבסיס הנתונים ולעדכן אותו.

    public void submitLogIn(View view){
        EditText emailField=findViewById(R.id.etLogEmail);
        EditText passField=findViewById(R.id.etLogPass);
        String email=emailField.getText().toString();
        String pass=passField.getText().toString();
        if (isMail(email)){
                signIn(email,pass);
        }
        else{
            Toast.makeText(LoginActivity.this, "Not an email.",
                    Toast.LENGTH_SHORT).show();
        }
    }
    // קולטת את פרטי המשתמש ומה שהזין ובודקת שהקלט תקין.

    private void signIn(String email, String password) {
        // [START sign_in_with_email]
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            // Sign in success, update UI with the signed-in user's information
                            Log.d(TAG, "signInWithEmail:success");
                            Toast.makeText(LoginActivity.this, "Registered Successfuly",
                                    Toast.LENGTH_SHORT).show();
                            FirebaseUser user = mAuth.getCurrentUser();
                            updateUI(user);
                        } else {
                            // If sign in fails, display a message to the user.
                            Log.w(TAG, "signInWithEmail:failure", task.getException());
                            Toast.makeText(LoginActivity.this, "Authentication failed.",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
                });
        // [END sign_in_with_email]
    }
    // מבצעת התחברות מול פיירבייס, אם הצליח מעבירה לפעולה שתמשיך למסך הבא

    private void updateUI (FirebaseUser user){
        if (user.getUid().equals("xhs2R2MvpNgURYaoqjbm4unPg1F2")){
            Intent toPastaIntent = new Intent(this, QueueStatusAdmin.class);
            toPastaIntent.putExtra("businessPressed",0);
            startActivity(toPastaIntent);
        }// pasta
        else if(user.getUid().equals("DjEnlMaWkxM4bvP66Vu7Ec6rZHZ2")) {
            Intent toMeatIntent = new Intent(this, QueueStatusAdmin.class);
            toMeatIntent.putExtra("businessPressed", 1);
            startActivity(toMeatIntent);
        }// meat
        else if(user.getUid().equals("yPVupWIEYXTioYawUfhhCkeLq5s2")) {
            Intent toGymIntent = new Intent(this, QueueStatusAdmin.class);
            toGymIntent.putExtra("businessPressed", 2);
            startActivity(toGymIntent);
        }// gym
        else if(user.getUid().equals("awq3FWOBZ7aBbXjutQGhGo0rgni2")) {
            Intent toSupermarketIntent = new Intent(this, QueueStatusAdmin.class);
            toSupermarketIntent.putExtra("businessPressed", 3);
            startActivity(toSupermarketIntent);
        }// supermarket
        else if(user.getUid().equals("WP5JVtI5lhW2g1fcsUrgRTa3Z4q1")) {
            Intent toPharmacyIntent = new Intent(this, QueueStatusAdmin.class);
            toPharmacyIntent.putExtra("businessPressed", 4);
            startActivity(toPharmacyIntent);
        }// pharmacy
        else{
            Intent toUserIntent = new Intent(this, BusinessesList.class);
            startActivity(toUserIntent);
        }
    }
    // ממיינת בעלי עסקים לדף המתאים להם ואת המשתמשים הרגילים לתפריט.
    // מעבירה אקסטרה שמכיל את סוג המשתמש כך שהדף ידע איזה מידע להציג.

}