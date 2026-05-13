package com.example.eventmanagement.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.eventmanagement.R;
import com.example.eventmanagement.activity.ParticipantActivity;
import com.example.eventmanagement.activity.form.EventFormActivity;
import com.example.eventmanagement.activity.form.ParticipantFormActivity;
import com.example.eventmanagement.database.DatabaseHelper;
import com.example.eventmanagement.model.Participant;

import java.util.List;

public class ParticipantAdapter extends BaseAdapter {
    ParticipantActivity activity;
    List<Participant> participantList;

    DatabaseHelper dbHelper;
    public ParticipantAdapter(ParticipantActivity activity, List<Participant> participantList) {
        this.activity = activity;
        this.participantList = participantList;
    }

    @Override
    public int getCount() {
        return participantList.size();
    }

    @Override
    public Object getItem(int position) {
        return participantList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // nếu item chưa tồn tại
        if(convertView == null){
            // tạo giao diện item từ file item_event.xml
            convertView = LayoutInflater.from(activity)
                    .inflate(R.layout.item_participant, parent, false);
        };
        TextView name = convertView.findViewById(R.id.textViewName);
        TextView codeParticipant = convertView.findViewById(R.id.textViewCodeParticipant);
        //icon sửa và xóa
        ImageView iconEdit = convertView.findViewById(R.id.imgEdit);
        ImageView iconDelete = convertView.findViewById(R.id.imgDelete);

        // lấy dữ liệu
        Participant participant = participantList.get(position);
        // hiển thị
        name.setText(participant.getName());
        codeParticipant.setText("Mã: " + participant.getCodeParticipant());

        // lấy mã người tham gia
        String code = participant.getCodeParticipant();

        // khởi tạo db
        dbHelper = new DatabaseHelper(activity);

        ///
        /// xóa người tham gia
        ///
        iconDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //gọi hàm xóa db
                dbHelper.deleteParticipant(code);
                // reset
                notifyDataSetChanged();

                // xóa khỏi giao diện
                participantList.remove(position);
                // toast
                Toast.makeText(
                        activity,
                        "Xóa thành công",
                        Toast.LENGTH_SHORT).show();
            }
        });


        ///
        /// sửa người tham gia
        ///
        iconEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                // mode là sửa sự kiện
                intent.putExtra("mode","EDIT");
                intent.putExtra("codeOfParticipant",code);

                // chuyển activity
                intent.setClass(activity,ParticipantFormActivity.class);
                activity.startActivity(intent);
            }
        });
        return convertView;
    }
}
