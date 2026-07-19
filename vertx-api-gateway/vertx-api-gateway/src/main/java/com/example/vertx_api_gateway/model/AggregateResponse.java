package com.example.vertx_api_gateway.model;

public class AggregateResponse {

    private String postTitle;
    private String authorName;

    public AggregateResponse() {
    }

    public AggregateResponse(String postTitle, String authorName) {
        this.postTitle = postTitle;
        this.authorName = authorName;
    }

    public String getPostTitle() {
        return postTitle;
    }

    public void setPostTitle(String postTitle) {
        this.postTitle = postTitle;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

}