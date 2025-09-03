package com.musicdiary.source.user;

import com.musicdiary.repository.BaseOperationCallback;
import com.musicdiary.repository.user.UserCallback;

public abstract class BaseUserAuthRemoteDataSource {

    public abstract void getLoggedUser(UserCallback userCallback);
    public abstract void logout(BaseOperationCallback operationCallback);
    public abstract void signUp(String email, String password, BaseOperationCallback operationCallback);
    public abstract void signIn(String email, String password, BaseOperationCallback operationCallback);
}
