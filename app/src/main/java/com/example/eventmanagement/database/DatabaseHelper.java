package com.example.eventmanagement.database;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.eventmanagement.model.AssignTicket;
import com.example.eventmanagement.model.Event;
import com.example.eventmanagement.model.Participant;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    // tên database
    private static final String DB_NAME = "EventManagementDB";

    // version
    private static final int DB_VERSION = 1;

    public DatabaseHelper(@Nullable Context context) {
        super(
                context,
                DB_NAME,
                null,
                DB_VERSION
        );
    }

    /// tạo bảng
    @Override
    public void onCreate(SQLiteDatabase db) {

        // bảng sự kin
        db.execSQL(
                "CREATE TABLE Event(" +
                        "codeTicket TEXT PRIMARY KEY," +
                        "name TEXT," +
                        "time TEXT," +
                        "location TEXT," +
                        "ticketSum INTEGER)"
        );

        // bảng danh sách ng tham gia
        db.execSQL(
                "CREATE TABLE Participant(" +
                        "codeParticipant TEXT PRIMARY KEY," +
                        "name TEXT)"

        );

        // bảng gán vé
        db.execSQL(
                "CREATE TABLE AssignTicket(" +
                        "codeTicket TEXT," +
                        "codeParticipant TEXT)"
        );
    }

    //
    // =================================== EVENT =======================================
    //

    // lấy tất cả dữ liệu
    public ArrayList<Event> getAllEvent(){
        // khởi tạo
        ArrayList<Event> listEvent = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        // câu lệnh
        Cursor cursor = db.rawQuery("SELECT * FROM Event", null);
        // lấy 5 giá trị( tương ứng trong model event)
        if(cursor.moveToFirst()){
            do{
                Event e = new Event(
                                cursor.getString(0),
                                cursor.getString(1),
                                cursor.getString(2),
                                cursor.getString(3),
                                cursor.getInt(4)
                        );
                listEvent.add(e);
            }while(cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return listEvent;
    };

    // thêm mới sự kiện
    public void addEvent(Event event){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL( "INSERT INTO Event(" +
                "codeTicket," +
                "name," +
                "time," +
                "location," +
                "ticketSum" +
                ")" +
                " VALUES(" +
                "'" + event.getCodeTicket() + "'," +
                "'" + event.getName() + "'," +
                "'" + event.getTime() + "'," +
                "'" + event.getLocation() + "'," +
                event.getTicketSum() +
                ")" );
        db.close();
    };

    // get danh sách sự kiện theo mã
    public Event getEventBycode( String codeTicket){
        SQLiteDatabase db = this.getReadableDatabase();
        // sql
        Cursor cursor = db.rawQuery("SELECT * FROM Event WHERE codeTicket = ?",new String[]{codeTicket});
        // khởi tạo sự kiện
        Event event = null;
        if(cursor.moveToFirst()){
            event = new Event(
                    cursor.getString(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getInt(4)
            );
        }
        cursor.close();
        db.close();
        return event;
    };

    // cập nhật danh sách sự kiện
    public void updateEvent(Event event){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(
                "UPDATE Event SET " +
                        "name = '" + event.getName() + "'," +
                        "time = '" + event.getTime() + "'," +
                        "location = '" + event.getLocation() + "'," +
                        "ticketSum = " + event.getTicketSum() +
                        " WHERE codeTicket = '" +
                        event.getCodeTicket() + "'"
        );
        db.close();
    };

    // xóa sự kiện
    public void deleteEvent(String codeTicket){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM Event WHERE codeTicket = ? " ,new Object[] {codeTicket});
        db.close();
    };

    //
    // =================================== participant =======================================
    //

     // lấy danh sách người tham gia
    public ArrayList<Participant> getAllParticipant(){
        ArrayList<Participant> participantList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Participant",null);
        if(cursor.moveToFirst()){
            do{
                Participant e = new Participant(
                        cursor.getString(0),
                        cursor.getString(1)

                );
                participantList.add(e);
            }while(cursor.moveToNext());
        };
        cursor.close();
        db.close();
        return participantList;
    };

    // thêm mới người tham gia
    public void addParticipant(Participant participant){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL( "INSERT INTO Participant(" +
                "codeParticipant," +
                "name" +
                ")" +
                " VALUES(" +
                "'" + participant.getCodeParticipant() + "'," +
                "'" + participant.getName() + "'" +
                ")" );
        db.close();
    };

    // lấy dánh sách theo mã
    public Participant getParticipantBycode( String codeParticipant){
        SQLiteDatabase db = this.getReadableDatabase();
        // sql
        Cursor cursor = db.rawQuery("SELECT * FROM Participant WHERE codeParticipant = ?",new String[]{codeParticipant});
        // khởi tạo sự kiện
        Participant participant = null;
        if(cursor.moveToFirst()){
            participant = new Participant(
                    cursor.getString(0),
                    cursor.getString(1)
            );
        }
        cursor.close();
        db.close();
        return participant;
    };

    // cập nhật người tham gia
    public void updateParticipant(Participant participant){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(
                "UPDATE Participant SET " +
                        "name = '" + participant.getName() + "'" +
                        " WHERE codeParticipant = '" +
                        participant.getCodeParticipant() + "'"
        );
        db.close();
    };

    // xóa người tham gia
    public void deleteParticipant(String codeParticipant){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM Participant WHERE codeParticipant = ? " ,new String[] {codeParticipant});
    };

    //
    // =================================== assignTicket =======================================
    //

    // lấy ds vé được gán
    public ArrayList<AssignTicket> getAllAssignTicket(){
        // khởi tạo
        ArrayList<AssignTicket> listAssignTicket = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        // câu lệnh
        Cursor cursor = db.rawQuery("SELECT * FROM AssignTicket", null);
        // lấy 5 giá trị( tương ứng trong model event)
        if(cursor.moveToFirst()){
            do{
                AssignTicket e = new AssignTicket(
                        cursor.getString(0),
                        cursor.getString(1)
                );
                listAssignTicket.add(e);
            }while(cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return listAssignTicket;
    };

    // thêm mới ds gán vé
    public void addAssignTicket(AssignTicket assignTicket){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL( "INSERT INTO AssignTicket(" +
                "codeTicket," +
                "codeParticipant" +
                ")" +
                " VALUES(" +
                "'" + assignTicket.getCodeTicket() + "'," +
                "'" + assignTicket.getCodeParticipant() + "'" +
                ")" );
        db.close();
    };

    ///
    /// =========================== Validate ===============
    ///
    public boolean checkEventExists(String codeTicket){
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                        "SELECT * FROM Event " +
                                "WHERE codeTicket = ?",
                        new String[]{codeTicket}
                );
        boolean exists = cursor.moveToFirst();
        cursor.close();
        db.close();
        return exists;
    }
    public boolean checkParticipantExists(String codeParticipant){
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                        "SELECT * FROM Participant " +
                                "WHERE codeParticipant = ?",
                        new String[]{codeParticipant}
                );
        boolean exists = cursor.moveToFirst();
        cursor.close();
        db.close();
        return exists;
    }
    @Override
    public void onUpgrade(
            SQLiteDatabase db,
            int oldVersion,
            int newVersion
    ) {

    }
}