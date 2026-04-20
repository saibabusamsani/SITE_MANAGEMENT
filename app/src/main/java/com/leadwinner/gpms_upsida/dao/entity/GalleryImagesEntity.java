package com.leadwinner.gpms_upsida.dao.entity;

import java.util.List;

/**
 * Created by Srinivasv on 8/19/2017.
 */
public class GalleryImagesEntity {

    private List<String> milestoneImages;

    private List<String> mbRecordingImages;

    private List<String> dprImages;
    private List<String> etlImageArray;

    public List<String> getEtlImageArray() {
        return etlImageArray;
    }

    public void setEtlImageArray(List<String> etlImageArray) {
        this.etlImageArray = etlImageArray;
    }

    public List<String> getMilestoneImages() {
        return milestoneImages;
    }

    public void setMilestoneImages(List<String> milestoneImages) {
        this.milestoneImages = milestoneImages;
    }

    public List<String> getMbRecordingImages() {
        return mbRecordingImages;
    }

    public void setMbRecordingImages(List<String> mbRecordingImages) {
        this.mbRecordingImages = mbRecordingImages;
    }

    public List<String> getDprImages() {
        return dprImages;
    }

    public void setDprImages(List<String> dprImages) {
        this.dprImages = dprImages;
    }

    @Override
    public String toString() {
        return "GalleryImagesEntity{" +
                "milestoneImages=" + milestoneImages +
                ", mbRecordingImages=" + mbRecordingImages +
                ", dprImages=" + dprImages +
                '}';
    }
}
