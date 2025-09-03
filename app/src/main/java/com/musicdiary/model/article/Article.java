package com.musicdiary.model.article;

import androidx.room.Embedded;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

import com.musicdiary.model.artist.Artist;
import com.musicdiary.model.user.User;

import java.util.Objects;


@Entity(foreignKeys = {@ForeignKey(entity = Artist.class,
            parentColumns = "uid",
            childColumns = "uidArtist",
            onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = User.class,
                parentColumns = "idToken",
                childColumns = "userId",
                onDelete = ForeignKey.CASCADE)
        })
public class Article {
    @PrimaryKey(autoGenerate = true)
    private long uid;

    private long uidArtist;

    // Embedding of the two attributes
    @Embedded(prefix = "source_")
    private ArticleSource source;

    private String author;
    private String title;
    private String description;
    private String url;
    private String urlToImage;
    private String publishedAt;
    private String content;
    private boolean liked;
    private String userId;
    private String artistName;


    public Article() {}
    public ArticleSource getSource() {
        return source;
    }
    public void setSource(ArticleSource source) {
        this.source = source;
    }
    public String getAuthor() {
        return author;
    }
    public void setAuthor(String author) {
        this.author = author;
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
    public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }
    public String getUrlToImage() {
        return urlToImage;
    }
    public void setUrlToImage(String urlToImage) {
        this.urlToImage = urlToImage;
    }
    public String getPublishedAt() {
        return publishedAt;
    }
    public void setPublishedAt(String publishedAt) {
        this.publishedAt = publishedAt;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public long getUid() {
        return uid;
    }
    public void setUid(long uid) {
        this.uid = uid;
    }
    public boolean getLiked() {
        return liked;
    }
    public void setLiked(boolean liked) {
        this.liked = liked;
    }
    public long getUidArtist() {return uidArtist;}
    public void setUidArtist(long uidArtist) {this.uidArtist = uidArtist;}
    public String getUserId() {return userId;}
    public void setUserId(String userId) {
        this.userId = userId;
    }
    public String getArtistName() {
        return artistName;
    }
    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return uidArtist == article.uidArtist &&
                liked == article.liked &&
                Objects.equals(source, article.source) &&
                Objects.equals(author, article.author) &&
                Objects.equals(title, article.title) &&
                Objects.equals(description, article.description) &&
                Objects.equals(url, article.url) &&
                Objects.equals(urlToImage, article.urlToImage) &&
                Objects.equals(publishedAt, article.publishedAt) &&
                Objects.equals(content, article.content) &&
                Objects.equals(userId, article.userId) &&
                Objects.equals(artistName, article.artistName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uidArtist, source, author, title, description, url, urlToImage, publishedAt, content, liked, userId, artistName);
    }

}
