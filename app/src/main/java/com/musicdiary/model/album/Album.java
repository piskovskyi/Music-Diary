package com.musicdiary.model.album;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.model.user.User;

import java.util.Objects;

@Entity(foreignKeys =
        {@ForeignKey(entity = Artist.class,
            parentColumns = "uid",
            childColumns = "uidArtist",
            onDelete = ForeignKey.CASCADE),
        @ForeignKey(entity = User.class,
                parentColumns = "idToken",
                childColumns = "userId",
                onDelete = ForeignKey.CASCADE)},
        indices = {
                @Index(value = {"name", "uidArtist", "releasedYear", "inDiary", "userId"}, unique = true)
        }

)
public class Album implements Parcelable {

    @PrimaryKey(autoGenerate = true)
    private long uid;

    private long uidArtist;

    private String idAlbum;
    private String idArtist; // This way two re-releases from the API can be added
    @SerializedName("strAlbum")
    private String name;
    @SerializedName("strArtist")
    private String nameArtist;
    @SerializedName("intYearReleased")
    private String releasedYear;
    @SerializedName("strLabel")
    private String label;
    @SerializedName("strGenre")
    private String genre;
    @SerializedName("strMood")
    private String mood;
    @SerializedName("strDescriptionEN")
    private String description;
    @SerializedName("strAlbumThumb")
    private String imageUrl;
    private String userId;
    private boolean inDiary;



    public Album(long uidArtist, String idAlbum, String idArtist, String name, String nameArtist,
                 String releasedYear, String label, String genre, String mood, String description,
                 String imageUrl, String userId, boolean inDiary) {
        this.uidArtist = uidArtist;
        this.idAlbum = idAlbum;
        this.idArtist = idArtist;
        this.name = name;
        this.nameArtist = nameArtist;
        this.releasedYear = releasedYear;
        this.label = label;
        this.genre = genre;
        this.mood = mood;
        this.description = description;
        this.imageUrl = imageUrl;
        this.userId = userId;
        this.inDiary = inDiary;
    }

    public Album(Album other) {
        this.uid = other.uid;
        this.uidArtist = other.uidArtist;
        this.idAlbum = other.idAlbum;
        this.idArtist = other.idArtist;
        this.name = other.name;
        this.nameArtist = other.nameArtist;
        this.releasedYear = other.releasedYear;
        this.label = other.label;
        this.genre = other.genre;
        this.mood = other.mood;
        this.description = other.description;
        this.imageUrl = other.imageUrl;
        this.userId = other.userId;
        this.inDiary = other.inDiary;
    }

    protected Album(Parcel in) {
        uid = in.readLong();
        uidArtist = in.readLong();
        idAlbum = in.readString();
        idArtist = in.readString();
        name = in.readString();
        nameArtist = in.readString();
        releasedYear = in.readString();
        label = in.readString();
        genre = in.readString();
        mood = in.readString();
        description = in.readString();
        imageUrl = in.readString();
        userId = in.readString();
        inDiary = in.readByte() != 0;
    }

    public static final Creator<Album> CREATOR = new Creator<Album>() {
        @Override
        public Album createFromParcel(Parcel in) {
            return new Album(in);
        }

        @Override
        public Album[] newArray(int size) {
            return new Album[size];
        }
    };

    @Override
    public boolean equals(Object o) { // Same fields of the UNIQUE Constraint are involved
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Album album = (Album) o;
        return Objects.equals(name, album.name) &&
                Objects.equals(uidArtist, album.uidArtist) &&
                Objects.equals(releasedYear, album.releasedYear) &&
                Objects.equals(inDiary, album.inDiary) &&
                Objects.equals(userId, album.userId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, nameArtist, releasedYear, userId);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeLong(uid);
        parcel.writeLong(uidArtist);
        parcel.writeString(idAlbum);
        parcel.writeString(idArtist);
        parcel.writeString(name);
        parcel.writeString(nameArtist);
        parcel.writeString(releasedYear);
        parcel.writeString(label);
        parcel.writeString(genre);
        parcel.writeString(mood);
        parcel.writeString(description);
        parcel.writeString(imageUrl);
        parcel.writeString(userId);
        parcel.writeByte((byte) (inDiary ? 1 : 0));
    }

    public long getUid() {
        return uid;
    }

    public void setUid(long uid) {
        this.uid = uid;
    }

    public long getUidArtist() {
        return uidArtist;
    }

    public void setUidArtist(long uidArtist) {
        this.uidArtist = uidArtist;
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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNameArtist() {
        return nameArtist;
    }

    public void setNameArtist(String nameArtist) {
        this.nameArtist = nameArtist;
    }

    public String getReleasedYear() {
        return releasedYear;
    }

    public void setReleasedYear(String releasedYear) {
        this.releasedYear = releasedYear;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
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

    public boolean getInDiary() {
        return inDiary;
    }

    public void setInDiary(boolean inDiary) {
        this.inDiary = inDiary;
    }


}
