package com.example.eventmanagement.model;

import java.io.Serializable;

public class Participant implements Serializable {
    private String codeParticipant;
    private String name;
    // luuw trạng thái checkbox
    private boolean checked;

    public boolean isChecked() {
        return checked;
    }

    public void setChecked(boolean checked) {
        this.checked = checked;
    }

    public Participant(String codeParticipant, String name) {
        this.codeParticipant = codeParticipant;
        this.name = name;
    }

    public String getCodeParticipant() {
        return codeParticipant;
    }

    public void setCodeParticipant(String codeParticipant) {
        this.codeParticipant = codeParticipant;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Participant() {
    }
}
