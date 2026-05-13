package com.example.eventmanagement.model;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

public class Event implements Serializable {
    // mã vé
    private String codeTicket;
    private String name;
    // ngày
    private String time;
    // địa điểm
    private String location;

    // tổng vé
    private int ticketSum;


    public Event() {
    }

    public Event(String codeTicket, String name, String time, String location, int ticketSum) {
        this.codeTicket = codeTicket;
        this.name = name;
        this.time = time;
        this.location = location;
        this.ticketSum = ticketSum;
    }

    public String getCodeTicket() {
        return codeTicket;
    }

    public void setCodeTicket(String codeTicket) {
        this.codeTicket = codeTicket;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String date) {
        this.time = date;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getTicketSum() {
        return ticketSum;
    }

    public void setTicketSum(int ticketSum) {
        this.ticketSum = ticketSum;
    }

}
