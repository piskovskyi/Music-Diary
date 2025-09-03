package com.musicdiary.source.user;

import com.musicdiary.database.MusicRoomDatabase;
import com.musicdiary.database.UserDao;
import com.musicdiary.model.user.User;
import com.musicdiary.repository.BaseOperationCallback;
import com.musicdiary.repository.user.UserCallback;
import com.musicdiary.utils.Constants;

import java.util.List;

public class UserLocalDataSource extends BaseUserLocalDataSource {
    private final UserDao userDao;

    public UserLocalDataSource(MusicRoomDatabase newsRoomDatabase) {
        this.userDao = newsRoomDatabase.userDao();

    }



    @Override
    public void getGuest(UserCallback userCallback) {
        User user = userDao.getUserByEmail(Constants.GUEST_EMAIL);
        if (user == null) {
            user = new User(Constants.GUEST_NAME, Constants.GUEST_EMAIL, Constants.GUEST_ID_TOKEN);
            userDao.insert(user);
        }
        userCallback.onSuccess(user);
    }


    @Override
    public void saveUserData(User user, BaseOperationCallback operationCallback) {
        MusicRoomDatabase.databaseWriteExecutor.execute(() -> {
            List<User> allUsers = userDao.getAll();

            if (user != null) {
                if (allUsers.contains(user)) {
                    allUsers.set(allUsers.indexOf(user), user);
                }
                else {
                    userDao.insert(user);
                }

                operationCallback.onSuccess();
            }
        });
    }
}
