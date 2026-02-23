package com.example.flashline;

import android.util.Log;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class FirebaseDB {

    static FirebaseDatabase database;
    private static boolean started = false;
    //businesses create
    private static Business[] businesses=null;
    private static MyCallback cb;

    public FirebaseDB(){
        cb=null;
        if(!started){
            database = FirebaseDatabase.getInstance("https://flashline-deb8e-default-rtdb.europe-west1.firebasedatabase.app/");
            businesses =new Business[5];
            Business pasta=new Business("pasta",database.getReference("pasta"));
            Business meat=new Business("meat",database.getReference("meat"));
            Business gym=new Business("gym",database.getReference("gym"));
            Business supermarket=new Business("supermarket",database.getReference("supermarket"));
            Business pharmacy=new Business("pharmacy",database.getReference("pharmacy"));
            businesses[0]=pasta;
            businesses[1]=meat;
            businesses[2]=gym;
            businesses[3]=supermarket;
            businesses[4]=pharmacy;
            for(int i=0;i<businesses.length;i++){
                getCongestion(i); // קריאה לפעולה getCongestion עבור כל בית עסק.

            }
            started=true;
        }
    }// מייצר את המערך של בתי העסקים ומוציא את המידע מהדאטה בייס בלי לחזור לפעולה.
    // זה מתרחש בהתחברות עוד לפני שהמשתמש התחבר על מנת לתת זמן למידע לחזור מהדאטה בייס.

    public FirebaseDB(MyCallback callback){
        cb=callback;
    }
    // כאן היא מקבלת מצביע callback שמעביר את המערך המעודכן וקורא לפעולה רלוונטית בתוכנית כשיש שינוי.

    public void getCongestion(int i) {
        // Read from the database
        DatabaseReference myRef = businesses[i].getMyRef(); // רפרנס רלוונטי לבית העסק שמחלצים לו את הדיווחים
        myRef.addValueEventListener(new ValueEventListener() {
            public void onDataChange(DataSnapshot dataSnapshot) {
                ArrayList<Report> listReport = new ArrayList<>(); // רשימת דיווחים מקומית עבור בית עסק.
                for (DataSnapshot postSnapShot : dataSnapshot.getChildren()) {
                    Report report = postSnapShot.getValue(Report.class);
                    if (report.date < System.currentTimeMillis() - 5400000) {
                        removeOutdated(myRef, report);
                    }
                    else{
                        listReport.add(report);
                    }
                } // עוברת על הדיווחים של בית עסק.
                // מסירה דיווח ישן ומוסיפה דיווחים עדכניים לרשימה.

                int moderateCount = 0;
                int heavyCount = 0;
                int standStillCount = 0;
                for (int j = 0; j < listReport.size(); j++) {
                    if (listReport.get(j).type.equals("Moderate")) {
                        moderateCount++;
                    }
                    if (listReport.get(j).type.equals("Heavy")) {
                        heavyCount++;
                    }
                    if (listReport.get(j).type.equals("Standstill")) {
                        standStillCount++;
                    }
                }
                // סופר כמה דיווחים מכל סוג קיימים בעזרת ריצה לאורך הרשימה המקומית.
                Log.d("Firebase", " Moderate "+moderateCount+" heavy "+heavyCount+" Standstill "+standStillCount);



                if(moderateCount == heavyCount && moderateCount == standStillCount && moderateCount==0){
                    businesses[i].setCurrCong("No reports");
                }
                else if (moderateCount > heavyCount && moderateCount > standStillCount) {
                    businesses[i].setCurrCong("Moderate");
                } else if (heavyCount >= moderateCount && heavyCount > standStillCount) {
                    businesses[i].setCurrCong("Heavy");
                } else if (standStillCount >= moderateCount && standStillCount >= heavyCount) {
                    businesses[i].setCurrCong("StandStill");
                }
                // משנה במיקום של בית העסק במערך הראשי של בתי העסקים את מצב העומס.
                // האפליקציה מחמירה ותמיד תרשום מצב עמוס יותר כאשר מספר הדיווחים זהה בין שני מצבים.

                if(cb!=null)
                    cb.callback(businesses);
                // למצב שבו הפעולה נקראה על ידי מצביע מפעולה אחרת באפליקציה, הפעולה כאן מפעילה אותה תוך החזרת מערך בתי העסקים המעודכן.
            }
            // פעולת עדכון העומס מתבצעת פרטנית לכל בית עסק ויודעת בסוף לחזור ולהפעיל פעולה ממחלקה אחרת הזקוקה למידע.

            public void onCancelled(DatabaseError error) {
                // Failed to read value
                Log.w("Error", "Failed to read value.", error.toException());
                businesses[i].setCurrCong("No Info");
            }
            // במידה ונכשלה הקריאה של המידע יירשם במקום העומס: "No Info".
        });

    }

    public void removeOutdated(DatabaseReference myRef, Report rep){
        myRef.child(rep.id).removeValue();
    }
    // הפעולה נקראת כאשר יש צורך להסיר דיווח מסוים. היא מסירה לפי המזהה של הדיווח שמשמש גם כמיקום שלו בבסיס נתונים.


    public Business[] getBusinesses(){
        return this.businesses;
    }
    // הפעולה מחזירה את מערך הבתי עסקים הנוכחי.
}
