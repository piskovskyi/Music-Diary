package com.musicdiary.source.user;

import static com.musicdiary.utils.Constants.*;

import androidx.annotation.NonNull;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseAuthWeakPasswordException;
import com.google.firebase.auth.FirebaseUser;
import com.musicdiary.model.user.User;
import com.musicdiary.repository.BaseOperationCallback;
import com.musicdiary.repository.user.UserCallback;

public class UserAuthRemoteDataSource extends BaseUserAuthRemoteDataSource {
    private final FirebaseAuth firebaseAuth;

    public UserAuthRemoteDataSource() {
        this.firebaseAuth = FirebaseAuth.getInstance();
    }

    @Override
    public void getLoggedUser(UserCallback userCallback) {
        FirebaseUser firebaseUser = firebaseAuth.getCurrentUser();
        if (firebaseUser == null) {
            userCallback.onFailure(new Exception("User not found"));
        } else {
            userCallback.onSuccess(new User(firebaseUser.getDisplayName(), firebaseUser.getEmail(), firebaseUser.getUid()));
        }
    }

    @Override
    public void logout(BaseOperationCallback operationCallback) {
        FirebaseAuth.AuthStateListener authStateListener = new FirebaseAuth.AuthStateListener() {
            @Override
            public void onAuthStateChanged(@NonNull FirebaseAuth firebaseAuth) {
                if (firebaseAuth.getCurrentUser() == null) {
                    firebaseAuth.removeAuthStateListener(this);
                    operationCallback.onSuccess();
                }
            }
        };
        firebaseAuth.addAuthStateListener(authStateListener);
        firebaseAuth.signOut();
    }

    @Override
    public void signUp(String email, String password, BaseOperationCallback operationCallback) {
        firebaseAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                FirebaseUser firebaseUser = firebaseAuth.getCurrentUser();
                if (firebaseUser != null) {
                    operationCallback.onSuccess();
                } else {
                    operationCallback.onFailure(new Exception(getErrorMessage(task.getException())));
                }
            } else {
                operationCallback.onFailure(new Exception(getErrorMessage(task.getException())));
            }
        });
    }

    @Override
    public void signIn(String email, String password, BaseOperationCallback operationCallback) {
        firebaseAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                FirebaseUser firebaseUser = firebaseAuth.getCurrentUser();
                if (firebaseUser != null) {
                    operationCallback.onSuccess();
                } else {
                    operationCallback.onFailure(new Exception(getErrorMessage(task.getException())));
                }
            } else {
                operationCallback.onFailure(new Exception(getErrorMessage(task.getException())));
            }
        });
    }


    private String getErrorMessage(Exception exception) {
        if (exception instanceof FirebaseAuthWeakPasswordException) {
            return WEAK_PASSWORD_ERROR;
        } else if (exception instanceof FirebaseAuthInvalidCredentialsException) {
            return INVALID_CREDENTIALS_ERROR;
        } else if (exception instanceof FirebaseAuthInvalidUserException) {
            return INVALID_USER_ERROR;
        } else if (exception instanceof FirebaseAuthUserCollisionException) {
            return USER_COLLISION_ERROR;
        }
        return UNEXPECTED_ERROR;
    }
}
