package com.musicdiary.utils;

public class Constants {

    public static final String SAMPLE_JSON_FILENAME = "sample.json";

    public static final int DATABASE_VERSION = 1;
    public static final String ARTICLES_DATABASE = "articles_DB";

    public static final String NEWS_API_URL = "https://newsapi.org/v2/";
    public static final String TOP_HEADLINES_ENDPOINT = "top-headlines";
    public static final String EVERYTHING_ENDPOINT = "everything";
    public static final String QUERY_PARAM = "q";
    public static final String TOP_HEADLINES_COUNTRY_PARAM = "country";
    public static final String TOP_HEADLINES_PAGE_SIZE_PARAM = "pageSize";
    public static final int TOP_HEADLINES_PAGE_SIZE = 100;
    public static final String MUSIC_API_ARTIST_SEARCH_URL = "https://www.theaudiodb.com/api/v1/json/2/search.php?";
    public static final int NEWS_REFRESH_TIMEOUT = 10000;

    public static final String UNEXPECTED_ERROR = "Unexpected error";
    public static final String API_KEY_ERROR = "API key error";
    public static final String RETROFIT_ERROR = "Retrofit error";
    public static final String WEAK_PASSWORD_ERROR = "The password is too weak";
    public static final String INVALID_CREDENTIALS_ERROR = "Invalid email or password";
    public static final String INVALID_USER_ERROR = "Invalid user";
    public static final String USER_COLLISION_ERROR = "A user with the same credentials is already registered";
    public static final String ARTIST_COLLISION_ERROR = "Artist already in the list.";

    public static final String SHARED_PREFERENCES_FILENAME = "com.musicdiary.preferences";
    public static final String SHARED_PREFERENCES_LAST_UPDATE = "0";

    public static final String CURRENT_USER_EXTRA_NAME = "user";
    public static final String CURRENT_ALBUM_EXTRA_NAME = "album";
    public static final String CURRENT_ARTIST_EXTRA_NAME = "artist";
    public static final String DEBUG_MODE = "debug";
    public static final String GUEST_NAME = "guest";
    public static final String GUEST_EMAIL = "guest";
    public static final String GUEST_ID_TOKEN = "guest";




}
