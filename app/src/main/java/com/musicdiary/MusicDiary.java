package com.musicdiary;

import android.app.Application;

public class MusicDiary extends Application {
    private boolean loggedUserChecked;

    public boolean getLoggedUserChecked() {
        return loggedUserChecked;
    }

    public void setLoggedUserChecked(boolean loggedUserChecked) {
        this.loggedUserChecked = loggedUserChecked;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        loggedUserChecked = false;
    }
}
