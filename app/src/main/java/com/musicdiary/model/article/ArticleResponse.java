package com.musicdiary.model.article;

import java.util.List;

public class ArticleResponse {

    public ArticleResponse(){}

    public ArticleResponse(List<Article> articles) {
        this.articles = articles;
    }

    public String status;
    public int totalResults;
    public List<Article> articles;

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getTotalResults() {
        return totalResults;
    }

    public void setTotalResults(int totalResults) {
        this.totalResults = totalResults;
    }

    public List<Article> getArticles() {
        return articles;
    }

    public void setArticles(List<Article> articles) {
        this.articles = articles;
    }
}
