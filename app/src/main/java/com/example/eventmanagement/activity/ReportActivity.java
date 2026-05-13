package com.example.eventmanagement.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.eventmanagement.R;
import com.example.eventmanagement.adapter.AssignTicketAdapter;
import com.example.eventmanagement.adapter.ReportAdapter;
import com.example.eventmanagement.database.DatabaseHelper;
import com.example.eventmanagement.model.Event;
import com.example.eventmanagement.model.Participant;

import java.util.ArrayList;

public class ReportActivity extends AppCompatActivity {
    // khai báo
    Spinner selectMonth;
    Button searchMonth;

    CheckBox eventFilter;
    ListView lvReport;

    // giá trị tháng được chọn
    String selectMonthValue = "";

    // khai báo fb
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_report);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // mapping
        selectMonth = (Spinner) findViewById(R.id.spinnerSelectMonth);
        searchMonth =(Button) findViewById(R.id.buttonSearchMonth);
        eventFilter =(CheckBox) findViewById(R.id.checkboxEventFilter);
        lvReport =(ListView) findViewById(R.id.textViewLvReport);

        ///
        /// hiển thị dropdown tháng
        ///
        // tạo mảng chứa tháng
        ArrayList<String> month = new ArrayList<>();
        month.add("Tất cả tháng");
        for(int i = 1 ; i<= 12 ; i++){
            month.add("  Tháng  " + i);
        };

        //adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item,month);
        selectMonth.setAdapter(adapter);

        // khởi tạo fb
        dbHelper = new DatabaseHelper(this);
        ///
        ///  hiển thị list thông tin
        ///
        ArrayList<Event> eventList = dbHelper.getAllEvent();
        ReportAdapter reportObject = new ReportAdapter(ReportActivity.this,eventList);
        lvReport.setAdapter(reportObject);

        ///
        ///  set tháng được chọn
        ///
        selectMonth.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if(position == 0){
                    selectMonthValue = "Tất cả tháng";
                }else{
                    // lấy text tháng được chọn
                    selectMonthValue = parent.getItemAtPosition(position).toString();
                };
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        ///
        ///  tìm kiếm
        ///
        searchMonth.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(selectMonthValue.equals("Tất cả tháng")){
                    //set adapter
                    ReportAdapter reportObject = new ReportAdapter(ReportActivity.this,eventList);
                    lvReport.setAdapter(reportObject);
                }
                else{
                    String monthValue = selectMonthValue.replace("  Tháng  ","");

                    ArrayList<Event> tempEvent = new ArrayList<>();
                    for(Event e: eventList){
                        String[] arr = e.getTime().split("/");
                        // lấy giá trị tháng vị trí 1
                        String month = arr[1];
                        if(month.equals(monthValue)){
                            tempEvent.add(e);
                        }
                    };
                    // set adapter
                    ReportAdapter adapter = new ReportAdapter(ReportActivity.this, tempEvent);
                    lvReport.setAdapter(adapter);

                };
            }
        });

        ///
        /// lọc dưới 50 vé
        ///
        eventFilter.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                if(isChecked){
                    ArrayList<Event> tempEvent = new ArrayList<>();
                    for(Event e: eventList){
                        if(e.getTicketSum()< 50){
                            tempEvent.add(e);
                        };
                    };
                    //set adapter
                    ReportAdapter reportObject = new ReportAdapter(ReportActivity.this,tempEvent);
                    lvReport.setAdapter(reportObject);
                }else{
                    //set adapter
                    ReportAdapter reportObject = new ReportAdapter(ReportActivity.this,eventList);
                    lvReport.setAdapter(reportObject);
                };
            }
        });

    }
}