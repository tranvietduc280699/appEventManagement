package com.example.eventmanagement.activity.form;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.eventmanagement.R;
import com.example.eventmanagement.activity.EventActivity;
import com.example.eventmanagement.database.DatabaseHelper;
import com.example.eventmanagement.model.AssignTicket;
import com.example.eventmanagement.model.Event;

import java.util.ArrayList;

public class EventFormActivity extends AppCompatActivity {
    // khai báo
    // tên form thêm mới sự kiện
    TextView addEventTitle;
    //
    EditText codeTicket;
    EditText name;
    EditText time;
    EditText ticketSum;
    EditText location;
    // hủy và lưu
    Button cancel;
    Button save;

    // khai báo db
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event_form);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // mapping
        // tên tiêu đề
        addEventTitle =(TextView) findViewById(R.id.textViewAddEventTitle);
        //
        codeTicket =(EditText) findViewById(R.id.editTextCode) ;
        name =(EditText) findViewById(R.id.editTextName) ;
        time =(EditText) findViewById(R.id.editTextTime) ;
        ticketSum =(EditText) findViewById(R.id.editTextTicketSum) ;
        location =(EditText) findViewById(R.id.editTextAddress) ;
        // hủy, lưu
        cancel =(Button) findViewById(R.id.buttonCancel);
        save =(Button) findViewById(R.id.buttonSave);

        // nhận dữ liệu từ cha
        Intent intent= getIntent();
        String mode =getIntent().getStringExtra("mode");
        String eventCodeTicket = getIntent().getStringExtra("eventCodeTicket");

        ///
        ///  hủy bỏ
        ///
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // quay lại trang
                finish();
            }
        });

        // khởi tạo db cho thêm mới và sửa
        dbHelper = new DatabaseHelper(this);

        ///
        ///  thêm mới
        ///
        if(mode.equals("ADD")){
            // click lưu thêm mới sự kiện
            save.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    // lấy dữ liệu từ EditText
                    String eventCode = codeTicket.getText().toString();
                    String eventName = name.getText().toString();
                    String eventDate = time.getText().toString();
                    String eventTicket = ticketSum.getText().toString();
                    String eventLocation = location.getText().toString();
                    // object sự kiện
                    Event eventObj = new Event(
                            eventCode,
                            eventName,
                            eventDate,
                            eventLocation,
                            Integer.parseInt(eventTicket)
                    );
                    if(dbHelper.checkEventExists(eventCode)){
                        Toast.makeText(
                                EventFormActivity.this,
                                "Mã sự kiện đã tồn tại",
                                Toast.LENGTH_SHORT
                        ).show();
                        return;
                    }else{
                        // thêm list sự kiện vào db
                        dbHelper.addEvent(eventObj);

                        // toast
                        Toast.makeText(EventFormActivity.this,
                                "Thêm mới thành công",
                                Toast.LENGTH_SHORT).show();
                        // quay lại trang
                        finish();
                    };
                }
            });
        };

        ///
        ///  sửa sự kiện
        ///
         if(mode.equals("EDIT")){
             // set text hiển thị
             addEventTitle.setText("Cập nhật sự kiện");
             save.setText("Cập nhật");
             // set text mã sự kiện
             codeTicket.setEnabled(false);

             // lấy list sự kiện theo mã
             Event currentEvent = dbHelper.getEventBycode(eventCodeTicket);

             codeTicket.setText(currentEvent.getCodeTicket());
             name.setText(currentEvent.getName());
             time.setText(currentEvent.getTime());
             ticketSum.setText(String.valueOf(currentEvent.getTicketSum()));
             location.setText(currentEvent.getLocation());

             // sự kiện click cập nhật
             Event finalCurrentEvent = currentEvent;
             save.setOnClickListener(new View.OnClickListener() {
                 @Override
                 public void onClick(View v) {
                     int assigned = 0;

                     // gọi db lấy danh sách đã gán
                     ArrayList<AssignTicket> listAssign = dbHelper.getAllAssignTicket();
                     for(AssignTicket e : listAssign){
                         if(e.getCodeTicket().equals(finalCurrentEvent.getCodeTicket())){
                             assigned++;
                         }
                     }
                     //set tổng vé
                     int newTicketSum = Integer.parseInt(ticketSum.getText().toString());
                     if(newTicketSum < assigned){
                         Toast.makeText(
                                 EventFormActivity.this,
                                 "Tổng vé không được nhỏ hơn số vé đã gán",
                                 Toast.LENGTH_SHORT
                         ).show();
                         return;
                     } else{
                         // set
                         finalCurrentEvent.setCodeTicket(codeTicket.getText().toString());
                         finalCurrentEvent.setName(name.getText().toString());
                         finalCurrentEvent.setTime(time.getText().toString());
                         finalCurrentEvent.setTicketSum(newTicketSum);
                         finalCurrentEvent.setLocation(location.getText().toString());

                         // gọi hàm cập nhật
                         dbHelper.updateEvent(finalCurrentEvent);

                         // toast
                         Toast.makeText(
                                 EventFormActivity.this,
                                 "Cập nhật thành công",
                                 Toast.LENGTH_SHORT).show();
                         finish();
                     };
                 }
             });
         };
    }
}