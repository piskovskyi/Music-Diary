package com.musicdiary.model.trend;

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
public class Trend implements Parcelable {

    @PrimaryKey(autoGenerate = true)
    private long uid;

    private String idTrend;
    private String idAlbum;
    private String idArtist;
    @SerializedName("intChartPlace")
    private String intChartPlace;
    @SerializedName("strAlbum")
    private String nameAlbum;
    @SerializedName("strArtist")
    private String nameArtist;
    @SerializedName("intDateAdded")
    private String dateAdded;
    @SerializedName("strType") // ex. iTunes
    private String source;
    @SerializedName("strCountry") // ex. us, it, gb, fr, de
    private String country;
    @SerializedName("strAlbumThumb")
    private String imageAlbumUrl;
    @SerializedName("strArtistThumb")
    private String imageArtistUrl;
    private String userId;


    public Trend(String idTrend, String idAlbum, String idArtist, String intChartPlace,
                 String nameAlbum, String nameArtist, String dateAdded, String source,
                 String country, String imageAlbumUrl, String imageArtistUrl, String userId) {
        this.idTrend = idTrend;
        this.idAlbum = idAlbum;
        this.idArtist = idArtist;
        this.intChartPlace = intChartPlace;
        this.nameAlbum = nameAlbum;
        this.nameArtist = nameArtist;
        this.dateAdded = dateAdded;
        this.source = source;
        this.country = country;
        this.imageAlbumUrl = imageAlbumUrl;
        this.imageArtistUrl = imageArtistUrl;
        this.userId = userId;
    }

    public Trend(Trend other) {
        this.uid = other.uid;
        this.idTrend = other.idTrend;
        this.idAlbum = other.idAlbum;
        this.idArtist = other.idArtist;
        this.intChartPlace = other.intChartPlace;
        this.nameAlbum = other.nameAlbum;
        this.nameArtist = other.nameArtist;
        this.dateAdded = other.dateAdded;
        this.source = other.source;
        this.country = other.country;
        this.imageAlbumUrl = other.imageAlbumUrl;
        this.imageArtistUrl = other.imageArtistUrl;
        this.userId = other.userId;
    }


    protected Trend(Parcel in) {
        uid = in.readLong();
        idTrend = in.readString();
        idAlbum = in.readString();
        idArtist = in.readString();
        intChartPlace = in.readString();
        nameAlbum = in.readString();
        nameArtist = in.readString();
        dateAdded = in.readString();
        source = in.readString();
        country = in.readString();
        imageAlbumUrl = in.readString();
        imageArtistUrl = in.readString();
        userId = in.readString();
    }

    public static final Creator<Trend> CREATOR = new Creator<Trend>() {
        @Override
        public Trend createFromParcel(Parcel in) {
            return new Trend(in);
        }

        @Override
        public Trend[] newArray(int size) {
            return new Trend[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel parcel, int i) {

        parcel.writeLong(uid);
        parcel.writeString(idTrend);
        parcel.writeString(idAlbum);
        parcel.writeString(idArtist);
        parcel.writeString(intChartPlace);
        parcel.writeString(nameAlbum);
        parcel.writeString(nameArtist);
        parcel.writeString(dateAdded);
        parcel.writeString(source);
        parcel.writeString(country);
        parcel.writeString(imageAlbumUrl);
        parcel.writeString(imageArtistUrl);
        parcel.writeString(userId);
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Trend trend = (Trend) o;
        return Objects.equals(idTrend, trend.idTrend);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idTrend);
    }


    public long getUid() {
        return uid;
    }

    public void setUid(long uid) {
        this.uid = uid;
    }

    public String getIdTrend() {
        return idTrend;
    }

    public void setIdTrend(String idTrend) {
        this.idTrend = idTrend;
    }

    public String getIdAlbum() {
        return idAlbum;
    }

    public void setIdAlbum(String idAlbum) {
        this.idAlbum = idAlbum;
    }

    public String getIdArtist() {
        return idArtist;
    }

    public void setIdArtist(String idArtist) {
        this.idArtist = idArtist;
    }

    public String getIntChartPlace() {
        return intChartPlace;
    }

    public void setIntChartPlace(String intChartPlace) {
        this.intChartPlace = intChartPlace;
    }

    public String getNameAlbum() {
        return nameAlbum;
    }

    public void setNameAlbum(String nameAlbum) {
        this.nameAlbum = nameAlbum;
    }

    public String getNameArtist() {
        return nameArtist;
    }

    public void setNameArtist(String nameArtist) {
        this.nameArtist = nameArtist;
    }

    public String getDateAdded() {
        return dateAdded;
    }

    public void setDateAdded(String dateAdded) {
        this.dateAdded = dateAdded;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getImageAlbumUrl() {
        return imageAlbumUrl;
    }

    public void setImageAlbumUrl(String imageAlbumUrl) {
        this.imageAlbumUrl = imageAlbumUrl;
    }

    public String getImageArtistUrl() {
        return imageArtistUrl;
    }

    public void setImageArtistUrl(String imageArtistUrl) {
        this.imageArtistUrl = imageArtistUrl;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }
}
