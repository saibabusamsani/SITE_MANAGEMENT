package com.leadwinner.gpms_upsida.dao.entity;
//
//import org.springframework.core.io.FileSystemResource;
//import org.springframework.util.MultiValueMap;

import java.io.Serializable;

/**
 * Created by Lopamudra on 9/05/2017.
 */
public class WorkWiseDocumentEntity implements Serializable {



    private String id;

    private long createdAt;

    private String name;
    private String winCode;


    private String documentName;
//    private MultiValueMap<String,Object> asdfas;

    public boolean isForDE() {
        return isForDE;
    }

    public void setForDE(boolean forDE) {
        isForDE = forDE;
    }


    private boolean isForDE;


    private boolean isFolder;

    private long modifiedAt;


//    private FileSystemResource documentEncodedString;

    private String fileExtension;

    public String getFileExtension() {
        return fileExtension;
    }

    public void setFileExtension(String fileExtension) {
        this.fileExtension = fileExtension;
    }

//    public FileSystemResource getDocumentEncodedString() {
//        return documentEncodedString;
//    }

//    public void setDocumentEncodedString(FileSystemResource documentEncodedString) {
//        this.documentEncodedString = documentEncodedString;
//    }

    public String getId() {
        return id;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public String getName() {
        return name;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public void setFolder(boolean folder) {
        isFolder = folder;
    }

    public boolean isFolder() {
        return isFolder;
    }

    public String getDocumentName() {
        return documentName;
    }


    public long getModifiedAt() {
        return modifiedAt;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setId(String id) {
        this.id = id;
    }
    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    @Override
    public String toString() {
        return "WorkWiseDocumentEntity{" +
                "id='" + id + '\'' +
                ", createdAt=" + createdAt +
                ", name='" + name + '\'' +
                ", documentName='" + documentName + '\'' +
                ", isFolder=" + isFolder +
                ", modifiedAt=" + modifiedAt +
                '}';
    }

    public void setName(String name) {
        this.name = name;
    }
}
