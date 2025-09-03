package com.musicdiary.repository.user;

import com.musicdiary.model.user.User;

public interface UserCallback {

    void onSuccess(User user);
    void onFailure(Exception exception);


    /*void onSuccessUserSave(User user);*/



}
