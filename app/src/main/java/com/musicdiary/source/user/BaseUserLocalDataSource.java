package com.musicdiary.source.user;

import com.musicdiary.model.user.User;
import com.musicdiary.repository.BaseOperationCallback;
import com.musicdiary.repository.user.UserCallback;

public abstract class BaseUserLocalDataSource {
    public abstract void getGuest(UserCallback userCallback);
    public abstract void saveUserData(User user, BaseOperationCallback operationCallback);

}
