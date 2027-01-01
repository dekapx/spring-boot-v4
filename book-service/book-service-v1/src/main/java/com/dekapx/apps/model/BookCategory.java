package com.dekapx.apps.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public enum BookCategory {
    AI_ENGINEERING("AI Engineering"),
    ALGORITHM_DATA_STRUCTURES("Algorithm & Data Structures"),
    AUTHOR("Author"),
    PROGRAMMING("Programming"),
    DEVOPS("DevOps"),
    DATABASE("Database");

    String category;

    BookCategory(String category) {
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    public List<String> getBookCategories() {
        List<String> bookCategories = new ArrayList<>();
        Arrays.stream(BookCategory.values())
                .forEach(o -> bookCategories.add(o.getCategory()));
        return bookCategories;
    }
}
