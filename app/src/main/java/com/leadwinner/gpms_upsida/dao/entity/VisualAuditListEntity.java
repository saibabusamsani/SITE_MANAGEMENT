package com.leadwinner.gpms_upsida.dao.entity;

/**
 * Created by Srinivasv on 12/28/2017.
 */
public class VisualAuditListEntity {

    private String id;

    private String feedback;

    private String residentName;

    private long createdAt;

    private String residentEmail;

    private String firstName;

    private String lastName;

    private String designationName;

    private int readStatus;

    private String employeeName;

    public String getId() {
        return id;
    }

    public String getResidentName() {
        return residentName;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getDesignationName() {
        return designationName;
    }

    public int getReadStatus() {
        return readStatus;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    @Override
    public String toString() {
        return "VisualAuditListEntity{" +
                "id='" + id + '\'' +
                ", feedback='" + feedback + '\'' +
                ", residentName='" + residentName + '\'' +
                ", createdAt=" + createdAt +
                ", residentEmail='" + residentEmail + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", designationName='" + designationName + '\'' +
                ", readStatus=" + readStatus +
                ", employeeName='" + employeeName + '\'' +
                '}';
    }
}
