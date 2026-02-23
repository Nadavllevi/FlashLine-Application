package com.example.flashline;

import com.google.firebase.database.DatabaseReference;

public class Business {
    private String name;
    private String currCong;
    private DatabaseReference myRef;

    public Business(String name,DatabaseReference myRef){
        this.name=name;
        this.currCong="null";
        this.myRef=myRef;
    }
    public String getCurrCong(){
        return this.currCong;
    }
    public String getName(){
        return this.name;
    }
    public DatabaseReference getMyRef(){
        return this.myRef;
    }

    public void setCurrCong(String currCong) {
        this.currCong = currCong;
    }
}
// מחלקה המשמשת לשמירת בתי העסקים והאינפורמציה שלהם בנוחות.
