package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CommentDto {

    private Long id;
    private String content;
    private String createDate;
    private Long post;

    public CommentDto(Long id, String content, String createDate, Long post) {
        this.id = id;
        this.content = content;
        this.createDate = createDate;
        this.post = post;
    }

    public Long getId() {
        return id;
    }

    public String getContent() {
        return content;
    }

    @JsonProperty("create_date")
    public String getCreateDate() {
        return createDate;
    }

    public Long getPost() {
        return post;
    }
}