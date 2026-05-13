package com.example.eventmanagement;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.eventmanagement.activity.AssignTicketActivity;
import com.example.eventmanagement.activity.EventActivity;
import com.example.eventmanagement.activity.ParticipantActivity;
import com.example.eventmanagement.activity.ReportActivity;

public class MainActivity extends AppCompatActivity {
    // khai báo
    LinearLayout  event;
    LinearLayout participants;
    LinearLayout assignTicket;
    LinearLayout reports;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        /// mapping
        event =(LinearLayout) findViewById(R.id.textViewEvent);
        participants = (LinearLayout) findViewById(R.id.textViewParticipants);
        assignTicket = (LinearLayout) findViewById(R.id.textViewAssignTickets);
        reports =(LinearLayout) findViewById(R.id.textViewReports);

        // sự kiện
        event.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // chuyển sang activity khác
                Intent intent = new Intent();
                intent.setClass(MainActivity.this, EventActivity.class);
                startActivity(intent);
            }
        });

        // người tham gia
        participants.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // chuyển sang activity khác
                Intent intent = new Intent();
                intent.setClass(MainActivity.this, ParticipantActivity.class);
                startActivity(intent);
            }
        });

        // gán vé
        assignTicket.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // chuyển sang activity khác
                Intent intent = new Intent();
                intent.setClass(MainActivity.this, AssignTicketActivity.class);
                startActivity(intent);
            }
        });

        // báo cáo
        reports.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // chuyển sang activity khác
                Intent intent = new Intent();
                intent.setClass(MainActivity.this,ReportActivity.class);
                startActivity(intent);
            }
        });

    }
}