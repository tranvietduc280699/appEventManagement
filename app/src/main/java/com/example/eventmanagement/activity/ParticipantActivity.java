package com.example.eventmanagement.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.eventmanagement.R;
import com.example.eventmanagement.activity.form.ParticipantFormActivity;
import com.example.eventmanagement.adapter.ParticipantAdapter;
import com.example.eventmanagement.database.DatabaseHelper;
import com.example.eventmanagement.model.Event;
import com.example.eventmanagement.model.Participant;

import java.util.ArrayList;

public class ParticipantActivity extends AppCompatActivity {
    // khai báo
    //public static ArrayList<Participant> participantInfo;
    ParticipantAdapter adapter;
    // khai báo list sự kiện
    ListView lvParticipant;
    // khai báo button thêm mới
    Button addparticipant;

    // khai báo
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_participant);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // mapping
        lvParticipant =(ListView) findViewById(R.id.textViewLvParticipant);
        addparticipant =(Button) findViewById(R.id.buttonAddParticipant);

        // gọi hàm load dữ liệu
        loadData();

        ///
        ///  sự kiện click thêm mới người tham gia
        ///
        addparticipant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent();
                intent.putExtra("mode","ADD");
                intent.setClass(ParticipantActivity.this, ParticipantFormActivity.class);
                startActivity(intent);
            }
        });
    }
    // loadData
    private void loadData(){
        // khởi tạo db
        dbHelper = new DatabaseHelper(this);
        // lấy tất cả dữ liệu
        ArrayList<Participant> participantList = dbHelper.getAllParticipant();

        // adapter
        adapter = new ParticipantAdapter(this,participantList);
        // map vào list
        lvParticipant.setAdapter(adapter);
    }
    // loading khi mởi tab EventActivity này
    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }
}