package com.leadwinner.gpms_upsida.dao.entity;

public class VersionEntity {

    private String winCode;

    private String dwgFileName;

    private String urn;

    private String url;

    private String svfName;

    private int version;

    private long date;

    private String fileNumber;

    private boolean latestVersion;

    public VersionEntity(String winCode, String dwgFileName, String urn, String url, String svfName, int version, long date, boolean latestVersion) {
        this.winCode = winCode;
        this.dwgFileName = dwgFileName;
        this.urn = urn;
        this.url = url;
        this.svfName = svfName;
        this.version = version;
        this.date = date;
        this.latestVersion = latestVersion;
    }

    public String getWinCode() {
        return winCode;
    }

    public void setWinCode(String winCode) {
        this.winCode = winCode;
    }

    public String getDwgFileName() {
        return dwgFileName;
    }

    public void setDwgFileName(String dwgFileName) {
        this.dwgFileName = dwgFileName;
    }

    public String getUrn() {
        return urn;
    }

    public void setUrn(String urn) {
        this.urn = urn;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getSvfName() {
        return svfName;
    }

    public void setSvfName(String svfName) {
        this.svfName = svfName;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public long getDate() {
        return date;
    }

    public void setDate(long date) {
        this.date = date;
    }

    public boolean isLatestVersion() {
        return latestVersion;
    }

    public void setLatestVersion(boolean latestVersion) {
        this.latestVersion = latestVersion;
    }

    public String getFileNumber() {
        return fileNumber;
    }

    public void setFileNumber(String fileNumber) {
        this.fileNumber = fileNumber;
    }

    @Override
    public String toString() {
        return "VersionEntity{" +
                "winCode='" + winCode + '\'' +
                ", dwgFileName='" + dwgFileName + '\'' +
                ", urn='" + urn + '\'' +
                ", url='" + url + '\'' +
                ", svfName='" + svfName + '\'' +
                ", version=" + version +
                ", date=" + date +
                ", fileNumber='" + fileNumber + '\'' +
                ", latestVersion=" + latestVersion +
                '}';
    }
}
