package com.websolvia.educationapplication.ui.home.model;

public class Promo {

    private int imageResId;
    private String title;
    private String description;
    private String desc;


    public Promo(int imageResId, String title, String description, String desc) {
        this.imageResId = imageResId;
        this.title = title;
        this.description = description;
        this.desc = desc;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }
}
