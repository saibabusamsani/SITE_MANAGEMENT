package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "client")
public class ClientRoomEntity {

    @PrimaryKey(autoGenerate = true)
    private long id;  // This will map to the "_id" column (Primary Key)

    private int clientCode;  // This will map to the "clientCode" column
    private String clientName;  // This will map to the "clientName" column
    private String abbreviation;  // This will map to the "abbreviation" column

    // Getter and Setter methods

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getClientCode() {
        return clientCode;
    }

    public void setClientCode(int clientCode) {
        this.clientCode = clientCode;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getAbbreviation() {
        return abbreviation;
    }

    public void setAbbreviation(String abbreviation) {
        this.abbreviation = abbreviation;
    }
}
