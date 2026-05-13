package com.example.eventmanagement.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.eventmanagement.R;
import com.example.eventmanagement.activity.form.EventFormActivity;
import com.example.eventmanagement.adapter.EventAdapter;
import com.example.eventmanagement.database.DatabaseHelper;
import com.example.eventmanagement.model.Event;

import java.util.ArrayList;

public class EventActivity extends AppCompatActivity {
    EventAdapter adapter;
    // khai báo list sự kiện
    ListView lvEvent;
    // khai báo button thêm mới
    Button addEvent;
    // khái báo db
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // mapping
        lvEvent = (ListView) findViewById(R.id.textViewLvEvent);
        addEvent= (Button) findViewById(R.id.buttonAddEvent);

        // gọi hàm loading dữ liệu
        loadData();

        ///
        ///  sự kiện thêm mới
        ///
        addEvent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                // mode là thêm mới
                intent.putExtra("mode","ADD");
                intent.setClass(EventActivity.this, EventFormActivity.class);
                startActivity(intent);
            }
        });

    }

    // loadData
    private void loadData(){
        // khởi tạo db
        dbHelper = new DatabaseHelper(this);
        // lấy tất cả dữ liệu
        ArrayList<Event> eventList = dbHelper.getAllEvent();

        // adapter
        adapter = new EventAdapter(this,eventList);
        lvEvent.setAdapter(adapter);
    }

    // loading khi mởi tab EventActivity này
    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }
}