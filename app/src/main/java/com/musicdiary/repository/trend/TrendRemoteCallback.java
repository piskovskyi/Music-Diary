package com.musicdiary.repository.trend;

import com.musicdiary.model.trend.TrendResponse;

public interface TrendRemoteCallback {

    void onSuccess(TrendResponse trendResponse);
    void onFailure(Exception exception);

}
