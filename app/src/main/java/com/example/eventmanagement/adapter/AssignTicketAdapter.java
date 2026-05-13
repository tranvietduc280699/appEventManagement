package com.example.eventmanagement.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.eventmanagement.R;
import com.example.eventmanagement.activity.AssignTicketActivity;
import com.example.eventmanagement.activity.EventActivity;
import com.example.eventmanagement.model.Event;
import com.example.eventmanagement.model.Participant;

import java.util.ArrayList;
import java.util.List;

public class AssignTicketAdapter extends BaseAdapter {
    // activity
    AssignTicketActivity activity;
    List<Participant> participantList;

    // khởi tạo mảng cho ng tham gia được chọn
    public ArrayList<Participant> selectedParticipant = new ArrayList<>();
    public List<Participant> getParticipantList() {
        return participantList;
    }

    public void setParticipantList(List<Participant> participantList) {
        this.participantList = participantList;
    }


    public AssignTicketAdapter(AssignTicketActivity activity, List<Participant> participantList) {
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
            //LayoutInflater biến file xml thành view
            convertView = LayoutInflater.from(activity)
                    .inflate(R.layout.item_assign_ticket, parent, false);
        };
        //mapping

        // check box người tham gia
        CheckBox checkBoxParticipant = convertView.findViewById(R.id.checkBoxParticipant);
        // tên người tham gia
        TextView participantName=convertView.findViewById(R.id.textViewParticipantName);

        // lấy dữ liệu
        Participant participantObj = participantList.get(position);
        //set
        participantName.setText(participantObj.getName());

        ///
        ///  check box
        ///
        // hiển thị trạng thái checkbox
        checkBoxParticipant.setChecked(participantObj.isChecked());

        checkBoxParticipant.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
                participantObj.setChecked(isChecked);
                // nếu được chọn
                if(isChecked){
                    // thêm participant vào list
                    selectedParticipant.add(participantObj);
                }else{
                    // bỏ chọn thì xóa khỏi list
                    selectedParticipant.remove(participantObj);
                }
            }
        });

        return convertView;
    }
}
