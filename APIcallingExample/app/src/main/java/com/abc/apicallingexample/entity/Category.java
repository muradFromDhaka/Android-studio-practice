package com.abc.apicallingexample.entity;


import com.abc.apicallingexample.util.Constrants;

public class Category {

    private  Long id;
    private String name;

    private String imageUrl;
    private Long parentId;


    public Category() {
    }

    public Category(String name, String imageUrl, Long parentId) {
        this.name = name;
        this.imageUrl = imageUrl;
        this.parentId = parentId;
    }

    public Category(String name, Long parentId) {
        this.name = name;
        this.parentId = parentId;
    }

    public String getFullImageUrl(){

        if (imageUrl == null) return  null;
        if(imageUrl.startsWith("http")) return imageUrl;

        return Constrants.BASE_URL+imageUrl;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public Long getParentId() {
        return parentId;
    }
}
