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
import com.example.eventmanagement.activity.ParticipantActivity;
import com.example.eventmanagement.database.DatabaseHelper;
import com.example.eventmanagement.model.Event;
import com.example.eventmanagement.model.Participant;

public class ParticipantFormActivity extends AppCompatActivity {
    // khai báo
    // tên form thêm mới sự kiện
    TextView addParticipantTitle;
    EditText name;
    EditText codeParticipant;
    // hủy và lưu
    Button cancel;
    Button save;
    // khai báo db
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_participant_form);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // mapping
        addParticipantTitle =(TextView) findViewById(R.id.textViewAddParticipantTitle);
        //
        name=(EditText) findViewById(R.id.editTextName);
        codeParticipant =(EditText) findViewById(R.id.editTextCodeParticipant);

        // hủy, lưu
        cancel =(Button) findViewById(R.id.buttonCancel);
        save =(Button) findViewById(R.id.buttonSave);

        // nhận dữ liệu từ cha
        Intent intent= getIntent();
        String mode =getIntent().getStringExtra("mode");
        String codeOfParticipant = getIntent().getStringExtra("codeOfParticipant");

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

        //Khởi tạo db
        dbHelper = new DatabaseHelper(this);

        ///
        ///  thêm mới
        ///
        if(mode.equals("ADD")){
            // click lưu thêm mới ng tham gia
            save.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    // lấy dữ liệu từ EditText
                    String participantCode = codeParticipant.getText().toString();
                    String participantName = name.getText().toString();

                    // object
                    Participant newObj = new Participant(
                            participantCode,
                            participantName
                    );
                    if(dbHelper.checkParticipantExists(participantCode)){
                        Toast.makeText(
                                ParticipantFormActivity.this,
                                "Mã sự kiện đã tồn tại",
                                Toast.LENGTH_SHORT
                        ).show();
                        return;
                    }else{
                        // thêm vào db
                        dbHelper.addParticipant(newObj);

                        // toast
                        Toast.makeText(ParticipantFormActivity.this,
                                "Thêm mới thành công",
                                Toast.LENGTH_SHORT).show();
                        // quay lại trang
                        finish();
                    };

                }
            });
        };
        ///
        ///  sửa người tham gia
        ///
        if(mode.equals("EDIT")) {
            // set text hiển thị
            addParticipantTitle.setText("Cập nhật người tham gia");
            save.setText("Cập nhật");
            // set text mã sự kiện
            codeParticipant.setEnabled(false);

            // máp dữ liệu để hiển thị lên form
            Participant currentParticipant = dbHelper.getParticipantBycode(codeOfParticipant);

            codeParticipant.setText(currentParticipant.getCodeParticipant());
            name.setText(currentParticipant.getName());

            // sự kiện click cập nhật
            Participant finalCurrentEvent = currentParticipant;
            save.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finalCurrentEvent.setCodeParticipant(codeParticipant.getText().toString());
                    finalCurrentEvent.setName(name.getText().toString());

                    // gọi hàm db
                    dbHelper.updateParticipant(finalCurrentEvent);
                    // toast
                    Toast.makeText(
                            ParticipantFormActivity.this,
                            "Cập nhật thành công",
                            Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        }

    }
}