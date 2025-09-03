package com.musicdiary.source.trend;

import com.musicdiary.model.trend.Trend;
import com.musicdiary.repository.BaseOperationCallback;
import com.musicdiary.repository.trend.TrendLocalCallback;

import java.util.List;

public abstract class BaseTrendLocalDataSource {

    public abstract void getTrends(String userId, TrendLocalCallback trendLocalCallback);


    public abstract void updateTrend(Trend trend, BaseOperationCallback operationCallback);

    public abstract void insertTrend(Trend trend, BaseOperationCallback operationCallback);

    public abstract void insertTrends(List<Trend> trends, BaseOperationCallback operationCallback);

    public abstract void deleteTrend(Trend trend, BaseOperationCallback operationCallback);

}
