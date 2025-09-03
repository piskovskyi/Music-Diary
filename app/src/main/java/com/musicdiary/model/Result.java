package com.musicdiary.model;

import com.musicdiary.model.album.AlbumResponse;
import com.musicdiary.model.article.ArticleResponse;
import com.musicdiary.model.artist.ArtistResponse;
import com.musicdiary.model.trend.TrendResponse;
import com.musicdiary.model.user.User;

public abstract class Result {
    private Result() {}

    public boolean isSuccess() {
        return !(this instanceof Error);
    }

    /**
     * Class that represents a successful action during the interaction
     * with a Web Service or a local database.
     */
    public static final class ArticleSuccess extends Result {
        private final ArticleResponse articleResponse;
        private final boolean isFromRemote;
        public ArticleSuccess(ArticleResponse articleAPIResponse, boolean isFromRemote) {
            this.articleResponse = articleAPIResponse;
            this.isFromRemote = isFromRemote;
        }
        public ArticleResponse getData() {
            return articleResponse;
        }
        public boolean isFromRemote() {return isFromRemote;}
    }

    public static final class UserSuccess extends Result {
        private final User user;
        public UserSuccess(User user) {
            this.user = user;
        }
        public User getData() {
            return user;
        }
    }


    public static final class ArtistSuccess extends Result {
        private final ArtistResponse artistResponse;
        public ArtistSuccess(ArtistResponse artistResponse) {
            this.artistResponse = artistResponse;
        }
        public ArtistResponse getData() {
            return artistResponse;
        }
    }

    public static final class AlbumSuccess extends Result {
        private final AlbumResponse albumResponse;
        public AlbumSuccess(AlbumResponse albumResponse) {
            this.albumResponse = albumResponse;
        }
        public AlbumResponse getData() {
            return albumResponse;
        }
    }



    public static final class TrendSuccess extends Result {
        private final TrendResponse trendResponse;
        private final boolean isFromRemote;
        public TrendSuccess(TrendResponse trendResponse, boolean isFromRemote) {
            this.trendResponse = trendResponse;
            this.isFromRemote = isFromRemote;
        }
        public TrendResponse getData() {
            return trendResponse;
        }
        public boolean isFromRemote() {return isFromRemote;}
    }

    public static final class OperationSuccess extends Result {
        public OperationSuccess() {}
    }

    /**
     * Class that represents an error occurred during the interaction
     * with a Web Service or a local database.
     */
    public static final class Error extends Result {
        private final String message;
        public Error(String message) {
            this.message = message;
        }
        public String getMessage() {
            return message;
        }
    }

}
