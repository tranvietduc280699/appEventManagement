package com.example.eventmanagement.adapter;

import static androidx.core.content.ContextCompat.startActivity;

import android.app.AlertDialog;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.eventmanagement.R;
import com.example.eventmanagement.activity.EventActivity;
import com.example.eventmanagement.activity.form.EventFormActivity;
import com.example.eventmanagement.database.DatabaseHelper;
import com.example.eventmanagement.model.Event;

import java.util.ArrayList;
import java.util.List;

public class EventAdapter extends BaseAdapter {
    // activity
    EventActivity activity;
    List<Event> eventList;

    // khai báo db
    DatabaseHelper dbHelper;
    public EventAdapter(EventActivity activity, List<Event> eventList) {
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
            //LayoutInflater biến file xml thành view
            convertView = LayoutInflater.from(activity)
                    .inflate(R.layout.item_event, parent, false);
        }
        // mapping
        TextView name = convertView.findViewById(R.id.textViewName);
        TextView time = convertView.findViewById(R.id.textViewTime);
        TextView location = convertView.findViewById(R.id.textViewLocation);
        TextView ticketSum = convertView.findViewById(R.id.textViewTicketSum);

        ImageView iconEdit = convertView.findViewById(R.id.imgEdit);
        ImageView iconDelete = convertView.findViewById(R.id.imgDelete);

        // lấy dữ liệu
        Event event = eventList.get(position);

        // hiển thị
        name.setText(event.getName());
        time.setText("Ngày: " + event.getTime());
        location.setText("Địa điểm: " + event.getLocation());
        ticketSum.setText("Vé còn: " + event.getTicketSum());

        // lấy mã sự kiện
        String code = event.getCodeTicket();

        // khởi tạo db
        dbHelper = new DatabaseHelper(activity);
        ///
        /// xóa sự kiện
        ///
        iconDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // gọi hàm xóa sự kiện fb
                dbHelper.deleteEvent(code);

                // xóa khỏi gian diện
                eventList.remove(position);
                // reset
                notifyDataSetChanged();
                // toast
                Toast.makeText(
                        activity,
                        "Xóa thành công",
                        Toast.LENGTH_SHORT).show();
            }
        });


        ///
        /// sửa sự kiện
        ///
        iconEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                // mode là sửa sự kiện
                intent.putExtra("mode","EDIT");
                intent.putExtra("eventCodeTicket",code);

                // chuyển activity
                intent.setClass(activity, EventFormActivity.class);
                activity.startActivity(intent);
            }
        });

        return convertView;
    }
}