package com.example.graphql.input;

import java.util.List;

public class CategoryInput {
    private String name;
    private List<String> images;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public List<String> getImages() {
        return images;
    }
    public void setImages(List<String> images) {
        this.images = images;
    }
}
