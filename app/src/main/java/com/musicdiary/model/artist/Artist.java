package com.musicdiary.model.artist;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;
import com.musicdiary.model.user.User;

import java.util.Objects;

@Entity(foreignKeys =
        {@ForeignKey(entity = User.class,
            parentColumns = "idToken",
            childColumns = "userId",
            onDelete = ForeignKey.CASCADE)
        })
public class Artist implements Parcelable {

    @PrimaryKey(autoGenerate = true)
    private long uid;

    private String idArtist;
    @SerializedName("strArtist")
    private String name;
    @SerializedName("intFormedYear")
    private String formedYear;
    @SerializedName("strGenre")
    private String genre;
    @SerializedName("strMood")
    private String mood;
    @SerializedName("strBiographyEN")
    private String biography;
    @SerializedName("strCountry")
    private String country;
    @SerializedName("strArtistThumb")
    private String imageUrl;
    private String userId;


    public Artist(String idArtist, String name, String formedYear, String genre,
                  String mood, String biography, String country, String imageUrl, String userId) {
        this.idArtist = idArtist;
        this.name = name;
        this.formedYear = formedYear;
        this.genre = genre;
        this.mood = mood;
        this.biography = biography;
        this.country = country;
        this.imageUrl = imageUrl;
        this.userId = userId;
    }


    protected Artist(Parcel in) {
        idArtist = in.readString();
        name = in.readString();
        formedYear = in.readString();
        genre = in.readString();
        mood = in.readString();
        biography = in.readString();
        country = in.readString();
        imageUrl = in.readString();
        userId = in.readString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Artist artist = (Artist) o;
        return Objects.equals(name, artist.name) &&
                Objects.equals(formedYear, artist.formedYear) &&
                Objects.equals(userId, artist.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, formedYear, userId);
    }

    public static final Creator<Artist> CREATOR = new Creator<Artist>() {
        @Override
        public Artist createFromParcel(Parcel in) {
            return new Artist(in);
        }

        @Override
        public Artist[] newArray(int size) {
            return new Artist[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeString(name);
        parcel.writeString(formedYear);
        parcel.writeString(genre);
        parcel.writeString(mood);
        parcel.writeString(biography);
        parcel.writeString(country);
        parcel.writeString(imageUrl);
    }


    public long getUid() {
        return uid;
    }

    public void setUid(long uid) {
        this.uid = uid;
    }

    public String getIdArtist() {
        return idArtist;
    }

    public void setIdArtist(String idArtist) {
        this.idArtist = idArtist;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFormedYear() {
        return formedYear;
    }

    public void setFormedYear(String formedYear) {
        this.formedYear = formedYear;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public String getBiography() {
        return biography;
    }

    public void setBiography(String biography) {
        this.biography = biography;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
