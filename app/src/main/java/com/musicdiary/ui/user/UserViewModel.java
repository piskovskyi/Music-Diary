package com.musicdiary.ui.user;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.musicdiary.model.Result;
import com.musicdiary.repository.user.UserRepository;

public class UserViewModel extends ViewModel {

    private final UserRepository userRepository;
    private final MutableLiveData<Result> userMutableLiveData;

    public UserViewModel(UserRepository userRepository) {
        this.userRepository = userRepository;
        this.userMutableLiveData = new MutableLiveData<>();
    }


    public MutableLiveData<Result> getUserMutableLiveData() {
        return userMutableLiveData;
    }


    public void getUser(String email, String password, boolean isUserRegistered) {
        userRepository.accessUser(email, password, isUserRegistered, result -> {
            if (result.isSuccess()) {
                getLoggedUser();
            }
            else {
                userMutableLiveData.postValue(result); // Result.Error is the same for all models
            }
        });
    }

    public void getLoggedUser() {
        userRepository.getLoggedUser(userMutableLiveData::postValue);
    }

    public void logout() {
        userRepository.logout(result -> {
            if (result.isSuccess()) {
                userMutableLiveData.postValue(new Result.UserSuccess(null));
            }
        });
    }

    public void getGuest() {
        userRepository.getGuest(userMutableLiveData::postValue);
    }


}