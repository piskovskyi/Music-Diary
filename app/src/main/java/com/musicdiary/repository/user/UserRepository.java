package com.musicdiary.repository.user;

import com.musicdiary.model.user.User;
import com.musicdiary.model.Result;
import com.musicdiary.repository.BaseOperationCallback;
import com.musicdiary.repository.OperationCallback;
import com.musicdiary.repository.RepositoryCallback;
import com.musicdiary.source.user.BaseUserAuthRemoteDataSource;
import com.musicdiary.source.user.BaseUserLocalDataSource;

public class UserRepository {

    private final BaseUserAuthRemoteDataSource userRemoteDataSource;
    private final BaseUserLocalDataSource userLocalDataSource;

    public UserRepository(BaseUserAuthRemoteDataSource userRemoteDataSource,
                          BaseUserLocalDataSource userLocalDataSource) {
        this.userRemoteDataSource = userRemoteDataSource;
        this.userLocalDataSource = userLocalDataSource;
    }


    //@Override
    //public MutableLiveData<Result>
    public void accessUser(String email, String password,
                        boolean isUserRegistered,
                        RepositoryCallback repositoryCallback) {
        if (isUserRegistered) {
            userRemoteDataSource.signIn(email, password, new OperationCallback(repositoryCallback));
        } else {
            userRemoteDataSource.signUp(email, password, new BaseOperationCallback() {
                @Override
                public void onSuccess() {
                    getLoggedUser(result -> {
                        if (result.isSuccess()) {
                            saveUserData(((Result.UserSuccess) result).getData(), repositoryCallback);
                        }
                        else {
                            Result.Error resultError = new Result.Error("Impossible to save the user.");
                            repositoryCallback.onComplete(resultError);
                        }
                    });
                }

                @Override
                public void onFailure(Exception exception) {
                    Result.Error resultError = new Result.Error(exception.getMessage());
                    repositoryCallback.onComplete(resultError);
                }
            });
        }
    }

    public void getGuest(RepositoryCallback repositoryCallback){
        userLocalDataSource.getGuest(new UserCallbackAdapter(repositoryCallback));
        //this.isGuest = true;
    }


    public void getLoggedUser(RepositoryCallback repositoryCallback) {
        userRemoteDataSource.getLoggedUser(new UserCallbackAdapter(repositoryCallback));
    }


    public void saveUserData(User user, RepositoryCallback repositoryCallback){
        userLocalDataSource.saveUserData(user, new OperationCallback(repositoryCallback));
    }

    //@Override
    //public MutableLiveData<Result>
    public void logout(RepositoryCallback repositoryCallback) {
        userRemoteDataSource.logout(new OperationCallback(repositoryCallback));
        //return userMutableLiveData;
    }




    private static class UserCallbackAdapter implements UserCallback {
        private final RepositoryCallback repositoryCallback;

        public UserCallbackAdapter(RepositoryCallback repositoryCallback) {
            this.repositoryCallback = repositoryCallback;
        }

        @Override
        public void onSuccess(User user) {
            Result.UserSuccess result = new Result.UserSuccess(user);
            repositoryCallback.onComplete(result);
        }

        @Override
        public void onFailure(Exception exception) {
            Result.Error resultError = new Result.Error(exception.getMessage());
            repositoryCallback.onComplete(resultError);
        }
    }
}