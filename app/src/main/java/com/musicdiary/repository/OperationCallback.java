package com.musicdiary.repository;

import com.musicdiary.model.Result;

public class OperationCallback implements BaseOperationCallback{

    private final RepositoryCallback repositoryCallback;

    public OperationCallback(RepositoryCallback repositoryCallback) {
        this.repositoryCallback = repositoryCallback;
    }

    public void onSuccess() {
        Result.OperationSuccess result = new Result.OperationSuccess();
        repositoryCallback.onComplete(result);
    }

    public void onFailure(Exception exception) {
        Result.Error resultError = new Result.Error(exception.getMessage());
        repositoryCallback.onComplete(resultError);
    }
}
