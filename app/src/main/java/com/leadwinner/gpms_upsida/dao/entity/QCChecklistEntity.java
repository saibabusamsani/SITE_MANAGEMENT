package com.leadwinner.gpms_upsida.dao.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

/**
 * Created by Lopamudra on 16/03/2017.
 */

@Entity
public class QCChecklistEntity implements Serializable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String question;

    private String mainCategory;

    private String range;

    private String remarks;

    private int status;

    private String typeOfWorks;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTypeOfWorks() {
        return typeOfWorks;
    }

    public void setTypeOfWorks(String typeOfWorks) {
        this.typeOfWorks = typeOfWorks;
    }

    public String getRange() {
        return range;
    }

    public void setRange(String range) {
        this.range = range;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String name) {
        this.question = name;
    }

    public String getMainCategory() {
        return mainCategory;
    }

    public void setMainCategory(String mainCategory) {
        this.mainCategory = mainCategory;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "QCChecklistEntity{" +
                ", question='" + question + '\'' +
                ", mainCategory='" + mainCategory + '\'' +
                ", status=" + status +
                '}';
    }
}
