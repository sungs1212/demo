package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PostDto {

    private Long id;
    private String title;
    private String content;
    private String createDate;

    public PostDto(Long id, String title, String content, String createDate) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.createDate = createDate;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    @JsonProperty("create_date")
    public String getCreateDate() {
        return createDate;
    }
}