package com.example.eventmanagement.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import android.widget.TextView;

import com.example.eventmanagement.R;
import com.example.eventmanagement.activity.AssignTicketActivity;
import com.example.eventmanagement.activity.EventActivity;
import com.example.eventmanagement.activity.ParticipantActivity;
import com.example.eventmanagement.activity.ReportActivity;
import com.example.eventmanagement.database.DatabaseHelper;
import com.example.eventmanagement.model.AssignTicket;
import com.example.eventmanagement.model.Event;
import com.example.eventmanagement.model.Participant;

import java.util.ArrayList;
import java.util.List;

public class ReportAdapter extends BaseAdapter {
    // activity
    ReportActivity activity;
    List<Event> eventList;
    // khai báo db
    DatabaseHelper dbHelper;

    public ReportAdapter(ReportActivity activity, List<Event> eventList) {
        this.activity = activity;
        this.eventList = eventList;
    }

    @Override
    public int getCount() {
        return eventList.size();
    }

    @Override
    public Object getItem(int position) {
        return eventList.get(position);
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
                    .inflate(R.layout.item_report, parent, false);
        };

        // mapping;
        TextView eventName = convertView.findViewById(R.id.textViewEventName);
        TextView time = convertView.findViewById(R.id.textViewTime);
        TextView location = convertView.findViewById(R.id.textViewLocation);
        TextView codeticket = convertView.findViewById(R.id.textViewCodeTicket);
        TextView ticketSum = convertView.findViewById(R.id.textViewTicketSum);
        TextView remainingTicket = convertView.findViewById(R.id.textViewRemainingTicket);
        TextView participantCount = convertView.findViewById(R.id.textViewParticipantCount);

        // button xem người tham gia
        TextView viewParticipant = convertView.findViewById(R.id.textViewViewParticipant);

        ListView viewListParticipant = convertView.findViewById(R.id.textViewListParticipant);

        // kởi tạo db
        dbHelper = new DatabaseHelper(activity);

        // lấy danh sách sự kiện
        Event eventObj = eventList.get(position);

        // hển thị lên form
        eventName.setText("\uD83C\uDF89  " + eventObj.getName());
        time.setText(eventObj.getTime());
        location.setText(eventObj.getLocation());
        codeticket.setText("Mã : "+ eventObj.getCodeTicket());

        // set tổng vé, vé còn lại, ng tham gia
        // lấy dsach được gán trong db
        ArrayList<AssignTicket> assignList = dbHelper.getAllAssignTicket();

        int assigned = 0;
        for(AssignTicket e : assignList){
            if(e.getCodeTicket().equals(eventObj.getCodeTicket())){
                assigned++;
            }
        }
        if(assigned > 0){
            ticketSum.setText("Tổng vé : " + (eventObj.getTicketSum() + assigned));
            remainingTicket.setText("Vé còn lại : " + eventObj.getTicketSum());
            participantCount.setText("Người tham gia : " + assigned);
        }else{

            ticketSum.setText("Tổng vé : " + eventObj.getTicketSum());
            remainingTicket.setText("Vé còn lại : " + eventObj.getTicketSum());
            participantCount.setText("Người tham gia : 0");
        }

        ///
        ///  sự kiện xem người tham gia
        ///
        final int finalAssigned = assigned;
        viewParticipant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(finalAssigned == 0){
                    return;
                }else{
                    // hiện layout (nếu đang hiện)
                    if(viewListParticipant.getVisibility() == View.VISIBLE){
                        // ẩn
                        viewListParticipant.setVisibility(View.GONE);
                    }else{
                        // hiện
                        viewListParticipant.setVisibility(View.VISIBLE);
                    };

                    // luu tên người dược gán
                    ArrayList<String> listName = new ArrayList<>();

                    // lấy mã trong ob ng tham gia đc gán
                    ArrayList<Participant> participantList = dbHelper.getAllParticipant();
                    for(AssignTicket e: assignList){
                        if (e.getCodeTicket().equals(eventObj.getCodeTicket())) {

                            for(Participant p: participantList){
                                if (p.getCodeParticipant().equals(e.getCodeParticipant())) {
                                    // lấy tên ng tham gia
                                    listName.add(p.getName());
                                }
                            };
                        }
                    };
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(activity, android.R.layout.simple_list_item_1,listName);
                    viewListParticipant.setAdapter(adapter);
                };

            }
        });
        return convertView;
    }
}
