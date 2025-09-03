package com.musicdiary.repository.trend;

import com.musicdiary.model.trend.Trend;

import java.util.List;

public interface TrendLocalCallback {

    void onSuccess(List<Trend> trends);
    void onFailure(Exception exception);

}
