package com.musicdiary.repository.user;

import com.musicdiary.model.user.User;
import com.musicdiary.repository.BaseOperationCallback;

public interface IUserRepository {

    void getUser(String email, String password, boolean isUserRegistered,
                    UserCallback userResponseCallback);
    void accessGuest(UserCallback userResponseCallback);
    void logout(BaseOperationCallback userResponseCallback);
    void getLoggedUser(UserCallback userResponseCallback);

    void saveUserData(User user, UserCallback userResponseCallback);

    //void saveUserPreferences(String favoriteCountry, Set<String> favoriteTopics, String idToken);

}
