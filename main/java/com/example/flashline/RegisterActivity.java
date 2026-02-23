package com.example.flashline;

import static com.example.flashline.checkMail.isMail;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class RegisterActivity extends AppCompatActivity {
    private static final String TAG = "EmailPassword";
    // [START declare_auth]
    private FirebaseAuth mAuth;
    // [END declare_auth]

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();
        // [END initialize_auth]
    }
    // מביאה את מזהה האימות מול הפיירבייס של האפליקציה שלי

    public void submitRegister(View view){
        EditText emailField=findViewById(R.id.etRegEmail);
        EditText passField=findViewById(R.id.etRegPass);
        String email=emailField.getText().toString();
        String pass=passField.getText().toString();
        if (isMail(email)){
            createAccount(email,pass);
        }
        else{
            Toast.makeText(RegisterActivity.this, "Not an email.",
                    Toast.LENGTH_SHORT).show();
        }
    }
    // מקבל את הקלט מהמשתמש ובודק שזה תקין

    private void createAccount(String email, String password) {
        // [START create_user_with_email]
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            // Sign in success, update UI with the signed-in user's information
                            Log.d(TAG, "createUserWithEmail:success");
                            Toast.makeText(RegisterActivity.this, "Authentication Success.",
                                    Toast.LENGTH_SHORT).show();
                                    updateUI();
                        } else {
                            // If sign in fails, display a message to the user.
                            Log.w(TAG, "createUserWithEmail:failure", task.getException());
                            Toast.makeText(RegisterActivity.this, "Authentication failed.",
                                    Toast.LENGTH_SHORT).show();
                        }
                    }
                });
        // [END create_user_with_email]
    }
    // מבצע הרשמה מול פיירביס ומקפיץ הודעה מתאימה אם ההרשמה הצליחה או לא.

    private void updateUI() {
        Intent toLoginIntent = new Intent(this, LoginActivity.class);
        startActivity(toLoginIntent);
    }
    // מעבירה את המשתמש לאחר ההרשמה לדף ההתחברות.
}