package com.musicdiary.source.trend;
import com.musicdiary.repository.trend.TrendRemoteCallback;

public abstract class BaseTrendRemoteDataSource {

    public abstract void getTrends(String userId, TrendRemoteCallback trendRemoteCallback);
}
