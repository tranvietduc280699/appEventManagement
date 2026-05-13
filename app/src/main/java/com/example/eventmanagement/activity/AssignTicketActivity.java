package com.example.eventmanagement.activity;


import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.eventmanagement.R;
import com.example.eventmanagement.adapter.AssignTicketAdapter;
import com.example.eventmanagement.database.DatabaseHelper;
import com.example.eventmanagement.model.AssignTicket;
import com.example.eventmanagement.model.Event;
import com.example.eventmanagement.model.Participant;

import java.util.ArrayList;

public class AssignTicketActivity extends AppCompatActivity {
    // khai báo
    // dropdown
    Spinner dropdownEvent;
    // vé còn lại
    TextView remainingTickets;
    // list view người tham gia
    ListView lvParticipants;

    // button hủy và gán vé
    Button cancel;
    Button assignTickets;

    // khai báo sự kiện được chọn
    Event selectedEvent;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_assign_ticket);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // mapping
        dropdownEvent =(Spinner) findViewById(R.id.spinnerSelectevent);
        remainingTickets=(TextView) findViewById(R.id.textViewRemainingTickets);
        lvParticipants=(ListView) findViewById(R.id.textViewLvParticipants) ;
        cancel = (Button) findViewById(R.id.buttonCancel);
        assignTickets =(Button) findViewById(R.id.buttonAssignTicket);

        // khởi tạo db
        dbHelper = new DatabaseHelper(this);

        // lấy danh sách sự kiện
        ArrayList<Event> eventList = dbHelper.getAllEvent();

        // lấy list tên sự kiện để hiển thị
        ArrayList<String> listName = new ArrayList<>();
        listName.add("Chọn sự kiện");
        for(Event e : eventList){
            listName.add(e.getName());
        }

        ///
        ///  người tham gia
        ///
        // lấy danh sách người tham gia
        ArrayList<Participant> participantList =  dbHelper.getAllParticipant();

        AssignTicketAdapter prtObject = new AssignTicketAdapter(this, participantList);
        lvParticipants.setAdapter(prtObject);

        ///
        ///  button gán vé
        ///
        assignTickets.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(selectedEvent == null){
                    Toast.makeText(
                            AssignTicketActivity.this,
                            "Vui lòng chọn sự kiện",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }else{
                    // lấy mã sự kiện
                    String eventCode = selectedEvent.getCodeTicket();

                    // người tham gia đã chọn
                    ArrayList<Participant> listSelected = prtObject.selectedParticipant;

                    for(Participant e: listSelected){
                        String participantCode = e.getCodeParticipant();
                        AssignTicket eventObj = new AssignTicket(
                                eventCode,
                                participantCode
                        );
                        // gọi hàm thêm mới db
                        dbHelper.addAssignTicket(eventObj);
                    };
                    // set lại vé còn lại
                    selectedEvent.setTicketSum(selectedEvent.getTicketSum() - listSelected.size());

                    // gọi db cập nhật lại
                    dbHelper.updateEvent(selectedEvent);

                    remainingTickets.setText("Vé còn lại: " + selectedEvent.getTicketSum());

                    // xóa người tham gia đã được thêm vào list
                    prtObject.getParticipantList().removeAll(listSelected);

                    // xóa check box được chọn cho  ng tham gia
                    for(Participant e : listSelected){
                        e.setChecked(false);
                    }

                    // reset lại list ng tham gia
                    prtObject.notifyDataSetChanged();

                    // toast
                    Toast.makeText(AssignTicketActivity.this,
                            " Gán thành công, truy vấn trong báo cáo",
                            Toast.LENGTH_SHORT).show();
                };

            }
        });

        ///
        ///  list dropdown sự kiện
        ///
        //adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,listName);
        //set dropdown
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        dropdownEvent.setAdapter(adapter);

        // sự kiện click item
        dropdownEvent.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if(position == 0){
                    // reset vé
                    remainingTickets.setText("Vé còn lại: 0");

                    // xóa danh sách participant
                    participantList.clear();

                    // refresh listview
                    prtObject.notifyDataSetChanged();

                    return;
                } else{

                    // lấy ob sự kiện được chọn
                    selectedEvent = eventList.get(position - 1);

                    // reset danh sách participant
                    participantList.clear();
                    participantList.addAll(dbHelper.getAllParticipant());

                    // reset danh sách ng được gán
                    prtObject.selectedParticipant.clear();

                    //set vé còn lại
                    remainingTickets.setText("Vé còn lại: " + selectedEvent.getTicketSum());

                    // gọi hàm lấy danh sách gán vé
                    ArrayList<AssignTicket> assignTicketList = dbHelper.getAllAssignTicket();

                    // khởi tạo mảng tạm
                    ArrayList<Participant> removeList = new ArrayList<>();

                    // set lại danh sách người tham gia đã được chọn
                    for(AssignTicket e :assignTicketList){
                        //  mã sự kiện đang chọn
                        if(e.getCodeTicket().equals(selectedEvent.getCodeTicket())){
                            // tìm danh sách ng tham gia tương ứng
                            for(Participant p : participantList){
                                if(p.getCodeParticipant().equals(e.getCodeParticipant())){
                                    // thêm vào lít remove
                                    removeList.add(p);
                                }
                            }
                        };
                    };
                    // refresh listview
                    participantList.removeAll(removeList);

                    //reset
                    prtObject.notifyDataSetChanged();
                };
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        ///
        ///  button hủy
        ///
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // quay lại trang
                finish();
            }
        });
    }
}