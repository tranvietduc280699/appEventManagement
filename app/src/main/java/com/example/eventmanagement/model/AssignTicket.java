package com.example.eventmanagement.model;

public class AssignTicket {
    private String codeTicket;
    private String codeParticipant;

    public AssignTicket() {
    }

    public String getCodeTicket() {
        return codeTicket;
    }

    public void setCodeTicket(String codeTicket) {
        this.codeTicket = codeTicket;
    }

    public String getCodeParticipant() {
        return codeParticipant;
    }

    public void setCodeParticipant(String codeParticipant) {
        this.codeParticipant = codeParticipant;
    }

    public AssignTicket(String codeTicket, String codeParticipant) {
        this.codeTicket = codeTicket;
        this.codeParticipant = codeParticipant;
    }
}
