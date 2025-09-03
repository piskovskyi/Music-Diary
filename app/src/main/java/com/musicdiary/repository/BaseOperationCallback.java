package com.musicdiary.repository;

public interface BaseOperationCallback {


    void onSuccess();

    void onFailure(Exception exception);
}
