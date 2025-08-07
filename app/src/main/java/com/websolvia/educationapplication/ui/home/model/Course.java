package com.websolvia.educationapplication.ui.home.model;

public class Course {
    private String title;
    private String category;

    private String rating;
    private int imageResId;
    private int imgStar;

    public Course(String title, String category, String rating, int imageResId, int imgStar) {
        this.title = title;
        this.category = category;
        this.rating = rating;
        this.imageResId = imageResId;
        this.imgStar = imgStar;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getRating() {
        return rating;
    }

    public int getImageResId() {
        return imageResId;
    }

    // Setters (optional, if needed)
    public void setTitle(String title) {
        this.title = title;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

    public int getImgStar() {
        return imgStar;
    }

    public void setImgStar(int imgStar) {
        this.imgStar = imgStar;
    }
}

