package com.example.flashline;


public class Report {
    public String id;
    public long date;
    public String type;

    public Report(){
    }
    public Report(long date,String type){
        this.date=date;
        this.type=type;
        id="";
    }

}
// מחלקה שמסדרת את הדיווחים כך שישמרו את סוג הדיווח, זהות המדווח והזמן המדווח.
// פעולה זו מאפשרת לשמור בצורה נוחה את הדיווחים בפיירבייס, ולכן תכונותיה ציבוריות.
